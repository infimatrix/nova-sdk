# WhatsApp SDK Implementation Guide

This guide specifies how to add **WhatsApp Cloud API** integration to the existing **Nova SDK** (`nova-sdk`) by following its exact repository conventions, OpenAPI-first workflow, transport layer, exception hierarchy, and resource patterns.

> **Status Legend**
> - **[EXISTING]** — Already implemented in the current `nova-sdk` codebase.
> - **[PROPOSED]** — New backend APIs, OpenAPI contract entries, SDK resources, models, and tests required for WhatsApp support.
> - **Not in this repository** — Backend code (Django/DRF, Celery, Meta Graph API client, webhook receiver) lives in the separate Nova backend repository.

---

## 1. Architecture Overview

The SDK **never** calls Meta's WhatsApp Cloud API directly. Following the existing email architecture:
1. The **Nova Backend** stores Meta credentials (encrypted), manages template sync/approval with Meta, dispatches messages via Celery to Meta's Graph API (`POST https://graph.facebook.com/<version>/<phone_number_id>/messages`), and receives Meta delivery webhooks.
2. The **Nova SDK** communicates only with the Nova Backend REST API (`/api/v1/...`), reusing `HTTPTransport` / `TransportCore`, `NovaConfig`, `ApiResponse`, `PaginatedResponse`, and typed exceptions.

```mermaid
sequenceDiagram
    participant Dev as Developer App
    participant SDK as NovaClient (SDK)
    participant API as Nova Backend (/api/v1)
    participant Meta as Meta WhatsApp Cloud API

    Dev->>SDK: client.whatsapp.messages.send_template(...)
    SDK->>API: POST /api/v1/whatsapp/messages/send/ (allow_retry=False)
    API->>API: Validate tenant, integration, approved template & placeholders
    API-->>SDK: 202/201 ApiResponse(WhatsAppMessageLog)
    API->>Meta: POST /{phone_number_id}/messages (async Celery worker)
    Meta-->>API: { messages: [{ id: "wamid..." }] }
    Meta->>API: Webhook (sent / delivered / read / failed)
    API-->>Dev: Nova WebhookEvent (whatsapp.delivered / whatsapp.read / ...)
```

---

## 2. Reusable Components vs. Proposed Changes

### 2.1 Existing Components Reused As-Is **[EXISTING]**
- **Configuration & Auth**: `NovaConfig` (`sdks/python/src/nova_sdk/config.py`), `Authorization: Bearer <api_key|access_token>`, `X-Tenant-ID` tenant scoping.
- **HTTP Transport**: `TransportCore` and `HTTPTransport` (`sdks/python/src/nova_sdk/http.py`) — URL building under `/api/v1/`, `follow_redirects=False`, retry only on idempotent `GET`/`HEAD`/`OPTIONS`, `allow_retry=False` for send/mutation calls, envelope parsing, `X-Correlation-ID`.
- **Exception Hierarchy**: `NovaValidationError`, `NovaAuthenticationError`, `NovaPermissionError`, `NovaNotFoundError`, `NovaRateLimitError`, `NovaServerError`, `NovaRedirectError` (`sdks/python/src/nova_sdk/exceptions.py`).
- **Base Resource & Models**: `BaseResource`, `NovaModel` (`_model_base.py`), `parse_model()`, `ApiResponse`, `PaginatedResponse`, `iter_pages()`, `iter_items()`.
- **Contract Tooling**: `scripts/sync_openapi.py`, `scripts/gen_python_models.py`, `scripts/gen_python_async.py`, `scripts/gen_ts_types.py`, `scripts/gen_java_models.py`, `scripts/check_sdk_coverage.py`.

### 2.2 Proposed Modifications **[PROPOSED]**
| File | Change |
|---|---|
| `openapi/nova-api.yaml` | Add WhatsApp endpoints & schemas (synced from backend via `python scripts/sync_openapi.py SOURCE`) |
| `sdks/python/src/nova_sdk/models.py` | Add `WhatsAppTemplateStatus`, `WhatsAppTemplateCategory`, `WhatsAppMessageStatus`, extend `ProviderType` (e.g. `WHATSAPP_CLOUD = "WHATSAPP_CLOUD"`), extend `WebhookEvent` (`whatsapp.sent`, `whatsapp.delivered`, `whatsapp.read`, `whatsapp.failed`, `whatsapp.template_status_updated`) |
| `sdks/python/src/nova_sdk/client.py` | Attach `self.whatsapp = WhatsAppResource(self._transport, self)` (or flat `self.whatsapp_templates`, `self.whatsapp_messages`, `self.whatsapp_integrations`) |
| `sdks/python/src/nova_sdk/resources/whatsapp.py` | New resource module implementing integrations, templates, and messages |
| `sdks/python/src/nova_sdk/aio/` | Regenerated automatically via `python scripts/gen_python_async.py` |
| `sdks/typescript/src/resources/whatsapp.ts` + `client.ts` | Mirror resource in TypeScript |
| `sdks/java/src/main/java/com/infimatrix/nova/resources/WhatsAppApi.java` + `NovaClient.java` | Mirror resource in Java |
| `tests/conformance/scenarios.json` | Add WhatsApp conformance scenarios |

---

## 3. Proposed Backend REST API Contract **[PROPOSED]**

All endpoints follow Nova's existing envelope (`{ success, message, data, meta }`), auth (`Bearer`), tenant header (`X-Tenant-ID`), and trailing-slash conventions.

### 3.1 WhatsApp Integrations (WABA / Phone Number)
| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/v1/whatsapp/integrations/` | List tenant WhatsApp Business Account integrations (masked tokens) |
| `POST` | `/api/v1/whatsapp/integrations/` | Create integration (`name`, `waba_id`, `phone_number_id`, `access_token` write-only, `webhook_verify_token` write-only, `is_active`) |
| `GET` | `/api/v1/whatsapp/integrations/{id}/` | Get integration details (`has_access_token: bool`, never raw token) |
| `PATCH` | `/api/v1/whatsapp/integrations/{id}/` | Update integration or rotate `access_token` |
| `DELETE` | `/api/v1/whatsapp/integrations/{id}/` | Remove integration |

### 3.2 WhatsApp Templates & Meta Approval
| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/v1/whatsapp/templates/` | List templates (filter by `integration_id`, `status`, `category`, `language`) |
| `POST` | `/api/v1/whatsapp/templates/` | Create template and submit to Meta (`DRAFT` or `PENDING`) |
| `GET` | `/api/v1/whatsapp/templates/{id}/` | Get template definition, components, and Meta `rejection_reason` |
| `PATCH` | `/api/v1/whatsapp/templates/{id}/` | Update draft/rejected template |
| `DELETE` | `/api/v1/whatsapp/templates/{id}/` | Delete template from Nova and Meta |
| `POST` | `/api/v1/whatsapp/templates/{id}/submit/` | Submit draft template for Meta approval |
| `POST` | `/api/v1/whatsapp/templates/sync/` | Sync approval statuses from Meta for an integration |

**Template Lifecycle Statuses (`WhatsAppTemplateStatus`):**
`DRAFT` → `PENDING` → `APPROVED` | `REJECTED` | `PAUSED` | `DISABLED`

### 3.3 Sending Messages & Delivery Logs
| Method | Endpoint | Retried? | Purpose |
|---|---|---|---|
| `POST` | `/api/v1/whatsapp/messages/send/` | `allow_retry=False` | Send single template (or session text) message |
| `POST` | `/api/v1/whatsapp/messages/bulk-send/` | `allow_retry=False` | Batch send approved template to `contact_ids` (≤ 1000) |
| `GET` | `/api/v1/whatsapp/messages/logs/` | Yes (`GET`) | List paginated message logs (`status`, `search`, `ordering`) |
| `GET` | `/api/v1/whatsapp/messages/logs/{id}/` | Yes (`GET`) | Get message log details (includes `wamid`, `error_code`, timestamps) |

---

## 4. Dynamic Parameters & Placeholder Mapping

Meta WhatsApp templates use positional placeholders (`{{1}}`, `{{2}}`, ...) inside structured components (`HEADER`, `BODY`, `BUTTONS`). Unlike email's flat `variables` dict, WhatsApp requires mapping values to the correct component.

### Proposed Payload Shape
```python
components = {
    "header": [
        {"type": "text", "text": "Order #1042"}
        # OR media: {"type": "image", "link": "https://cdn.example.com/receipt.png"}
    ],
    "body": [
        {"type": "text", "text": "Alice"},      # maps to {{1}}
        {"type": "text", "text": "2026-12-31"}, # maps to {{2}}
    ],
    "buttons": [
        {
            "sub_type": "url",
            "index": 0,
            "parameters": [{"type": "text", "text": "track/1042"}], # maps to URL {{1}}
        }
    ],
}
```
The backend translates this structured payload directly into Meta's `template.components` array and validates that the parameter count matches the approved template before calling Meta.

---

## 5. Authentication, Token Management & Security

- **SDK ↔ Nova Backend**: Unchanged — uses `NOVA_API_KEY` or `NOVA_ACCESS_TOKEN` in `Authorization: Bearer ...` and `X-Tenant-ID`.
- **Nova Backend ↔ Meta Cloud API**:
  - System User `access_token` is **write-only** on `POST`/`PATCH /api/v1/whatsapp/integrations/` (mirroring `smtp_password` and `aws_secret_access_key` in `ProvidersResource`).
  - Never returned in `GET` responses; expose `has_access_token: bool` instead.
  - Stored encrypted at rest on the backend.
- **Webhook Verification**: Meta webhook signatures (`X-Hub-Signature-256`) are verified by the Nova backend, which then fans out normalized events to tenant webhooks registered via the existing `WebhooksResource`.

---

## 6. Error Handling & Delivery Status

- **Client-side validation**: Validate non-empty `integration_id`, `template_id`, E.164 `recipient_phone`, and `len(contact_ids) <= 1000` before calling `_transport.request()`, raising `NovaValidationError`.
- **No automatic retries on send**: Pass `allow_retry=False` on `send` and `bulk_send` (same pattern as `EmailsResource.send` and `bulk_send`).
- **Delivery status lifecycle (`WhatsAppMessageStatus`)**: `PENDING` → `QUEUED` → `SENT` → `DELIVERED` → `READ` (or `FAILED` with Meta error code/message stored in the log).
- **HTTP errors**: Mapped automatically by `map_api_error()` (`400` → `NovaValidationError`, `401` → `NovaAuthenticationError`, `403` → `NovaPermissionError`, `404` → `NovaNotFoundError`, `429` → `NovaRateLimitError`, `5xx` → `NovaServerError`).

---

## 7. Step-by-Step Implementation Plan

1. **Backend**: Implement WhatsApp integration, template, message, and webhook endpoints; expose them in drf-spectacular OpenAPI output.
2. **Sync OpenAPI contract**:
   ```bash
   python scripts/sync_openapi.py SOURCE --dry-run
   python scripts/sync_openapi.py SOURCE
   ```
3. **Add constants/enums** in `sdks/python/src/nova_sdk/models.py` (and equivalent TS/Java files).
4. **Implement resources**:
   - Python: `sdks/python/src/nova_sdk/resources/whatsapp.py`, wire into `NovaClient` (`client.py`).
   - TypeScript: `sdks/typescript/src/resources/whatsapp.ts`, wire into `NovaClient` (`client.ts`).
   - Java: `sdks/java/src/main/java/com/infimatrix/nova/resources/WhatsAppApi.java`, wire into `NovaClient.java`.
5. **Regenerate models and async client**:
   ```bash
   python scripts/gen_python_models.py
   python scripts/gen_python_async.py
   python scripts/gen_ts_types.py
   python scripts/gen_java_models.py
   ```
6. **Verify coverage & tests**:
   ```bash
   python scripts/check_sdk_coverage.py --strict
   pytest
   cd sdks/python && pytest
   cd sdks/typescript && npm run typecheck && npm test && npm run build
   cd sdks/java && mvn verify
   ```

---

## 8. Proposed End-to-End Python Usage Example **[PROPOSED]**

```python
from nova_sdk import NovaClient
from nova_sdk.exceptions import NovaAPIError, NovaValidationError

with NovaClient(
    base_url="https://nova.example.com",
    api_key="nova_key_...",
    tenant_id="00000000-0000-0000-0000-000000000001",
) as client:
    # 1. Select an active WhatsApp integration
    integrations = client.whatsapp.list_integrations()
    integration_id = integrations.items[0].id

    # 2. Choose an approved template
    templates = client.whatsapp.list_templates(
        integration_id=integration_id,
        status="APPROVED",
    )
    template = templates.items[0]

    # 3. Send template message with dynamic header, body, and button parameters
    try:
        log = client.whatsapp.send(
            integration_id=integration_id,
            recipient_phone="+14155552671",
            template_id=template.id,
            language="en_US",
            components={
                "header": [{"type": "text", "text": "Order #1042"}],
                "body": [
                    {"type": "text", "text": "Alice"},
                    {"type": "text", "text": "2026-12-31"},
                ],
                "buttons": [
                    {
                        "sub_type": "url",
                        "index": 0,
                        "parameters": [{"type": "text", "text": "track/1042"}],
                    }
                ],
            },
        )
        print("Queued WhatsApp message log:", log.id, log.status)
    except NovaValidationError as exc:
        print("Invalid request:", exc.message, exc.details)
    except NovaAPIError as exc:
        print("API error:", exc.status_code, exc.error_code, exc.correlation_id)
```

---

## 9. Missing Information (Must Be Decided in Backend First)

- Exact Meta Graph API version the backend will target (e.g., `v21.0`).
- Whether WhatsApp templates will extend the existing `/api/v1/templates/` model (with a `channel` field) or use a dedicated `/api/v1/whatsapp/templates/` namespace.
- Whether WhatsApp integrations will reuse `/api/v1/providers/` with `provider_type="WHATSAPP_CLOUD"` or use a dedicated `/api/v1/whatsapp/integrations/` endpoint.
- Exact rate-limit and bulk-send batch size limits for Meta Cloud API in the backend Celery workers.
