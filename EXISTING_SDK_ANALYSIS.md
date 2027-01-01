# Existing Nova SDK Analysis

This document describes the existing **Nova SDK** repository (`nova-sdk`) strictly based on its current source code and OpenAPI contract snapshot (`openapi/nova-api.yaml`). It does not describe any backend implementation (the backend lives in a separate repository).

---

## 1. Repository Structure & Architecture

The repository contains three official client libraries generated and verified against a single committed OpenAPI 3.x snapshot (`openapi/nova-api.yaml`):

| Language | Package Name | Directory | Entry Client Class |
|---|---|---|---|
| Python 3.10+ (sync + async) | `infimatrix-nova-sdk` | `sdks/python/` | `NovaClient` (`nova_sdk/client.py`), `AsyncNovaClient` (`nova_sdk/aio/client.py`) |
| TypeScript / Node.js 18.17+ | `@infimatrix/nova-sdk` | `sdks/typescript/` | `NovaClient` (`sdks/typescript/src/client.ts`) |
| Java 17+ | `com.infimatrix:nova-sdk` | `sdks/java/` | `NovaClient` (`sdks/java/src/main/java/com/infimatrix/nova/NovaClient.java`) |

> **Note:** Kotlin/Android and Go SDKs are **not implemented**. None of the packages are published to public registries; distribution is exclusively via Google Cloud Artifact Registry (`docs/distribution.md`).

### Top-Level Directories
- `openapi/`
  - `openapi/nova-api.yaml`: Committed OpenAPI snapshot of the Nova REST API (102 operations).
  - `openapi/sdk-exclusions.yaml`: 4 intentionally excluded operations (`POST/PATCH/PUT/DELETE emails/logs/`), leaving **98 required operations** implemented across all three SDKs.
  - `openapi/sdk-overlay.yaml`: Overlay patches applied by generators on top of the snapshot (`TemplateRenderResult`, extra `WebhookEndpointCreateUpdate` properties `secret`, `secret_masked`, `created_at`, `updated_at`, and `Logout.message`).
- `scripts/`
  - `sync_openapi.py`: Validates and updates `openapi/nova-api.yaml` from a local file or `https://` URL.
  - `gen_python_models.py`, `gen_python_async.py`, `gen_ts_types.py`, `gen_java_models.py`: Code generators for typed schemas/models and the async Python client.
  - `check_sdk_coverage.py`: Verifies every SDK matches the OpenAPI contract (`--strict`).
  - `verify_all.sh`: End-to-end verification runner.
- `tests/`
  - `tests/contract/`: Snapshot, overlay, SDK alignment, sync script, and release safeguard tests.
  - `tests/conformance/`: Cross-language conformance test suite with drivers for Python, TypeScript, and Java.

---

## 2. How the SDKs Are Created, Initialized, and Configured

### 2.1 Python (`nova_sdk`)
- **Configuration** (`sdks/python/src/nova_sdk/config.py`):
  - `NovaConfig` dataclass with validation in `__post_init__` → `validate()`.
  - Environment variable fallbacks:
    - `NOVA_BASE_URL` (default: `"http://localhost:8000"`)
    - `NOVA_API_KEY`
    - `NOVA_ACCESS_TOKEN`
    - `NOVA_TENANT_ID`
  - Normalizes `base_url`: validates scheme (`http`/`https`) and netloc, strips trailing slash and trailing `/api` or `/api/v1`.
  - Validates `timeout` (> 0, default `30.0`), `max_retries` (0..10, default `3`), `retry_backoff_factor` (≥ 0, default `0.5`), `tenant_id` (valid UUID string), and `default_headers` (mapping).
  - `_clean_credential()` strips whitespace and leading `"Bearer "` prefixes from `api_key` and `access_token`.
  - `_sanitize_secret()` masks credentials in `__repr__`.
  - `get_headers()` sets `Accept: application/json`, `User-Agent: Nova-Python-SDK/<version>`, `Authorization: Bearer <api_key|access_token>` (API key takes priority over JWT access token), and `X-Tenant-ID` if `tenant_id` is set.
- **Initialization** (`sdks/python/src/nova_sdk/client.py`):
  - `NovaClient` calls `build_config(...)`, instantiates `HTTPTransport(self._config, client=_http_client)`, and attaches 12 resource attributes:
    - `self.auth` (`AuthResource`)
    - `self.tenants` (`TenantsResource`)
    - `self.templates` (`TemplatesResource`)
    - `self.contacts` (`ContactsResource`)
    - `self.emails` (`EmailsResource`)
    - `self.providers` (`ProvidersResource`)
    - `self.webhooks` (`WebhooksResource`)
    - `self.analytics` (`AnalyticsResource`)
    - `self.campaigns` (`CampaignsResource`)
    - `self.audit` (`AuditResource`)
    - `self.users` (`UsersResource`)
    - `self.assets` (`AssetsResource`)
  - Supports context manager (`with NovaClient(...) as client:`) to close the underlying `httpx.Client`.
  - Context mutation helpers: `set_tenant_id()`, `with_tenant(tenant_id)` (context manager restoring prior tenant on exit), `set_auth_token()`, `set_api_key()`.
  - Pagination helpers: `NovaClient.iter_pages()` and `NovaClient.iter_items()`.

### 2.2 TypeScript (`@infimatrix/nova-sdk`)
- **Initialization** (`sdks/typescript/src/client.ts`):
  - `new NovaClient(options: NovaClientOptions = {})` resolves config via `resolveConfig(options)` and creates `HttpTransport`.
  - Attaches the same 12 resources as readonly properties (`auth`, `users`, `tenants`, `templates`, `contacts`, `emails`, `providers`, `webhooks`, `analytics`, `campaigns`, `audit`, `assets`).
  - Exposes `http` (`HttpTransport`) for low-level access to newer endpoints.
  - Concurrency-safe immutable derivation: `withTenant(tenantId)` and `withOptions(overrides)` return a new `NovaClient` instance without mutating the original.
  - Credentials are stored as non-enumerable properties (`hideCredential`) and redacted in `toJSON()` / `toString()` / `nodejs.util.inspect.custom`.

### 2.3 Java (`com.infimatrix:nova-sdk`)
- **Initialization** (`sdks/java/src/main/java/com/infimatrix/nova/NovaClient.java`):
  - Immutable, thread-safe client constructed via `NovaClient.builder()`.
  - Unset builder options fall back to `NOVA_*` environment variables.
  - Exposes accessor methods for the same 12 resources: `auth()`, `users()`, `tenants()`, `templates()`, `contacts()`, `emails()`, `providers()`, `webhooks()`, `campaigns()`, `analytics()`, `audit()`, `assets()`.
  - Derived variants (`withTenant`, `withAccessToken`, `withApiKey`, `with(RequestOptions)`) share the underlying `java.net.http.HttpClient` and connection pool.

---

## 3. Existing HTTP Transport, Envelope & Error Handling

In Python (`sdks/python/src/nova_sdk/http.py`), `TransportCore` holds logic shared by sync `HTTPTransport` and async `AsyncHTTPTransport`:

1. **URL Building** (`TransportCore.build_url`):
   - Prepends `/api/v1/` (avoiding duplication if already present).
   - Rejects `.` or `..` path segments (including URL-encoded) with `NovaValidationError`.
   - Appends a trailing slash unless the final path segment has a known file extension (`.csv`, `.json`, `.pdf`, `.png`, etc.).
2. **Headers** (`TransportCore._prepare_headers`):
   - Starts from `config.get_headers()`.
   - Allows per-request `tenant_id` override (validated as UUID, sets `X-Tenant-ID`).
   - Supports per-request `correlation_id` (`X-Correlation-ID`) and `custom_headers`.
3. **Redirects & Security**:
   - `follow_redirects=False` on `httpx.Client` to prevent credential leakage across redirect hops.
   - Any 3xx response raises `NovaRedirectError` with sanitized `Location` (embedded userinfo stripped).
4. **Retries**:
   - `IDEMPOTENT_METHODS = frozenset({"GET", "HEAD", "OPTIONS"})`.
   - Side-effect methods (`POST`, `PUT`, `PATCH`, `DELETE`) are **never** automatically retried unless `allow_retry=True` is explicitly passed.
   - Retryable status codes: `(429, 502, 503, 504)`.
   - Bounded exponential backoff (`retry_backoff_factor * 2**attempt`) with optional jitter, capped at `30.0s`, honoring `Retry-After`.
5. **Response Envelope Parsing** (`TransportCore._parse_success_response`):
   - Standard envelope: `{ "success": bool, "message": str, "data": ..., "meta": { "timestamp", "correlation_id", ... } }` → unwrapped into `ApiResponse[T]`.
   - HTTP `204` or empty body → `ApiResponse(data=None, success=True, ...)`.
   - `text/csv` → returns raw CSV string in `ApiResponse.data`.
   - Invalid JSON on a `Content-Type: application/json` response raises `NovaAPIError(error_code="INVALID_RESPONSE")`.
6. **Exception Hierarchy** (`sdks/python/src/nova_sdk/exceptions.py`):
   - `NovaError` (base: `message`, `status_code`, `error_code`, `details`, `correlation_id`)
     - `NovaConnectionError`
     - `NovaTimeoutError`
     - `NovaAPIError`
       - `NovaRedirectError` (3xx, includes `location`)
       - `NovaAuthenticationError` (401)
       - `NovaPermissionError` (403)
       - `NovaNotFoundError` (404)
       - `NovaValidationError` (400 and client-side validation)
       - `NovaRateLimitError` (429, includes `retry_after`)
       - `NovaServerError` (5xx)
   - `map_api_error()` maps HTTP status codes and parsed error envelopes (`{ error: { code, message, details } }`, legacy string `error`, or DRF field dicts) into typed exceptions.

---

## 4. Data Models & Pagination

- **Typed Models** (`sdks/python/src/nova_sdk/_model_base.py`):
  - `NovaModel` is a dataclass base implementing read-only `Mapping[str, Any]` over the untouched `raw` JSON dict.
  - Supports both attribute access (`template.name`) and dict-style access (`template["name"]`).
  - `from_dict()` parses nested models via `_nested` and maps renamed keys via `_aliases`. Unknown keys are preserved in `raw`.
- **Core Envelope & Enum Constants** (`sdks/python/src/nova_sdk/models.py`):
  - `EnvelopeMeta`, `PaginationInfo`, `ApiResponse[T]`, `PaginatedResponse[T]`.
  - String constant classes: `Role`, `TenantStatus`, `MembershipStatus`, `TemplateStatus` (`ACTIVE`, `DRAFT`, `ARCHIVED`), `ContactStatus`, `EmailMessageStatus` (`PENDING`, `QUEUED`, `PROCESSING`, `SENT`, `DELIVERED`, `FAILED`), `ProviderType` (`SMTP`, `AWS_SES`, `SENDGRID`, `MAILGUN`, `POSTMARK`, `MOCK`), `AuthenticationType` (`BASIC`, `NONE`, `OAUTH2`), `WebhookEvent`, and `AccessLogCategory` enum.

---

## 5. Key Existing APIs (Templates, Emails, Providers, Webhooks)

### 5.1 Templates (`TemplatesResource` — `sdks/python/src/nova_sdk/resources/templates.py`)
| Method | HTTP Endpoint | Purpose |
|---|---|---|
| `list(status, search, ordering, page, page_size, params, tenant_id)` | `GET /api/v1/templates/` | List tenant email templates (`PaginatedResponse[Template]`) |
| `get(template_id, tenant_id)` | `GET /api/v1/templates/{id}/` | Fetch a single template by UUID or slug |
| `create(name, subject, html_content, text_content, description, status, action_types, design_config, placeholders, tenant_id)` | `POST /api/v1/templates/` | Create a new template |
| `update(template_id, ...)` | `PATCH /api/v1/templates/{id}/` | Partially update a template |
| `delete(template_id, tenant_id)` | `DELETE /api/v1/templates/{id}/` | Delete a template |
| `render(template_id, variables, tenant_id)` | `POST /api/v1/templates/{id}/render/` | Render template `subject` and `html_content` with variables (`TemplateRenderResult`) |
| `activate(template_id, tenant_id)` | `PATCH /api/v1/templates/{id}/` | Convenience shortcut setting `status="ACTIVE"` |
| `archive(template_id, tenant_id)` | `PATCH /api/v1/templates/{id}/` | Convenience shortcut setting `status="ARCHIVED"` |

**How dynamic parameters / placeholders are defined and passed:**
- At **template creation/update**, placeholders are passed as a list of dicts:
  ```python
  placeholders=[
      {"name": "userName", "default_value": "Guest", "is_required": True},
      {"name": "otpCode", "default_value": "", "is_required": True},
  ]
  ```
- At **render time** (`templates.render`), dynamic values are passed as a flat key-value mapping:
  ```python
  result = client.templates.render(
      template_id="...",
      variables={"userName": "Alice", "otpCode": "482910"},
  )
  # result.subject, result.html_content
  ```
- Note from `openapi/sdk-overlay.yaml`: `TemplateRenderResult` is an overlay schema added because the committed OpenAPI snapshot mistakenly documented the response data as `TemplateRender` (the request body `{variables}`).

### 5.2 Emails (`EmailsResource` — `sdks/python/src/nova_sdk/resources/emails.py`)
| Method | HTTP Endpoint | Retried? | Purpose |
|---|---|---|---|
| `send(recipient_email, subject, recipient_name, sender_name, sender_email, html_content, text_content, template_id, template_name, note, tenant_id)` | `POST /api/v1/emails/logs/send/` | `allow_retry=False` | Single transactional email send (queued via Celery on server) |
| `bulk_send(template_id, contact_ids, sender_email, fallback_variables, provider_id, tenant_id)` | `POST /api/v1/emails/logs/bulk-send/` | `allow_retry=False` | Batch send to up to 1000 contact UUIDs using a template |
| `group_send(template_id, group_id, sender_email, fallback_variables, provider_id, tenant_id)` | `POST /api/v1/emails/logs/group-send/` | `allow_retry=False` | Send to all active contacts in a group using a template |
| `list_logs(status, search, ordering, page, page_size, params, tenant_id)` | `GET /api/v1/emails/logs/` | Yes (`GET`) | List paginated delivery logs |
| `get_log(email_log_id, tenant_id)` | `GET /api/v1/emails/logs/{id}/` | Yes (`GET`) | Full details of a delivery log |
| `preview(email_log_id, tenant_id)` | `GET /api/v1/emails/logs/{id}/preview/` | Yes (`GET`) | Rendered HTML, text, and metadata preview |
| `export_csv(status, search, ordering, as_bytes, params, tenant_id)` | `GET /api/v1/emails/logs/export/` | Yes (`GET`) | Export logs as CSV (`str` or `bytes`) via `request_raw()` |

**How template selection & dynamic values work in sending:**
- `emails.send()` accepts optional `template_id` (UUID) and `template_name` along with `html_content` / `text_content` — it does **not** have a `variables` parameter. To render variables for a single send, a developer calls `templates.render(template_id, variables={...})` first, then passes the rendered `subject` and `html_content` to `emails.send()`.
- `emails.bulk_send()` and `emails.group_send()` accept `template_id`, `provider_id` (optional routing override), and `fallback_variables: Mapping[str, Any]` (coerced to `dict[str, str]`).

### 5.3 Providers (`ProvidersResource` — `sdks/python/src/nova_sdk/resources/providers.py`)
| Method | HTTP Endpoint | Purpose |
|---|---|---|
| `list(...)` | `GET /api/v1/providers/` | List provider configurations |
| `get(provider_id, tenant_id)` | `GET /api/v1/providers/{id}/` | Retrieve configuration (write-only secrets are never returned; masked flags `has_password`, `has_secret_key` indicate presence) |
| `create(name, provider_type, senders, smtp_*, aws_*, rate_limit_per_minute, is_active, priority, encrypted_credentials, tenant_id)` | `POST /api/v1/providers/` | Create provider (`allow_retry=False`) |
| `update(provider_id, ...)` | `PATCH /api/v1/providers/{id}/` | Partial update (`allow_retry=False`) |

### 5.4 Webhooks (`WebhooksResource` — `sdks/python/src/nova_sdk/resources/webhooks.py`)
- Supports `list`, `get`, `create`, `update`, `delete` (plus secret rotation and test dispatch in the full file) under `/api/v1/webhooks/`.
- Events are defined in `WebhookEvent` (`contact.*`, `list.*`, `segment.*`, `email.*`, `custom_event.*`).
- Creating a webhook returns a signing `secret` prefixed with `whsec_` (exposed via `openapi/sdk-overlay.yaml`).

---

## 6. End-to-End Execution Flow

```text
Developer Code
   │
   ▼
NovaClient(api_key=..., base_url=..., tenant_id=...)
   │  └─ build_config() -> NovaConfig.validate()
   │  └─ HTTPTransport(config) -> httpx.Client(follow_redirects=False)
   │  └─ Attaches 12 Resource instances (e.g. client.templates, client.emails)
   ▼
client.templates.render(template_id, variables={...})
   │  └─ Validates template_id, URL-encodes via quote(..., safe="")
   │  └─ Builds JSON payload {"variables": {...}}
   ▼
HTTPTransport.request("POST", f"templates/{clean_id}/render/", json=payload)
   │  └─ TransportCore.build_url() -> "{base_url}/api/v1/templates/{id}/render/"
   │  └─ TransportCore._prepare_headers() -> Authorization: Bearer ..., X-Tenant-ID: ...
   │  └─ _send_request() -> retries only if idempotent (GET/HEAD/OPTIONS)
   │  └─ 2xx -> _parse_success_response() -> ApiResponse(data, success, message, meta)
   │  └─ 3xx -> _handle_redirect_response() -> NovaRedirectError
   │  └─ 4xx/5xx -> _handle_error_response() -> map_api_error() -> typed NovaAPIError
   ▼
parse_model(TemplateRenderResult, response.data)
   │
   ▼
TemplateRenderResult(subject=..., html_content=..., raw={...})
```

---

## 7. Practical Code Example (Python)

```python
from nova_sdk import NovaClient
from nova_sdk.exceptions import NovaAPIError, NovaValidationError

with NovaClient(
    base_url="https://nova.example.com",
    api_key="nova_key_...",
    tenant_id="00000000-0000-0000-0000-000000000001",
) as client:
    # 1. Create a template with placeholders
    template = client.templates.create(
        name="Welcome Email",
        subject="Welcome, {{userName}}!",
        html_content="<h1>Hello {{userName}}</h1><p>Code: {{otpCode}}</p>",
        placeholders=[
            {"name": "userName", "default_value": "Guest", "is_required": True},
            {"name": "otpCode", "default_value": "", "is_required": True},
        ],
    )

    # 2. Render template with dynamic variables
    rendered = client.templates.render(
        template.id,
        variables={"userName": "Alice", "otpCode": "482910"},
    )

    # 3. Send transactional email (non-retried POST)
    try:
        log = client.emails.send(
            recipient_email="alice@example.com",
            recipient_name="Alice",
            subject=rendered.subject,
            html_content=rendered.html_content,
            template_id=template.id,
        )
        print("Queued email log:", log.id)
    except NovaValidationError as exc:
        print("Validation failed:", exc.message, exc.details)
    except NovaAPIError as exc:
        print("API error:", exc.status_code, exc.error_code, exc.correlation_id)
```

---

## 8. Missing Information / Limitations Noted

- **Backend internals**: This repository contains only the SDKs and OpenAPI snapshot; backend Celery workers, DRF views, and database models are not present here.
- **No WhatsApp support yet**: Neither `openapi/nova-api.yaml` nor any SDK (`python`, `typescript`, `java`) contains WhatsApp endpoints, models, or `ProviderType` values.
- **TypeScript/Java resource method parity**: Full per-method details in this document were verified directly from the Python resources (`templates.py`, `emails.py`, `providers.py`, `webhooks.py`) and cross-checked with `client.ts`, `templates.ts`, `NovaClient.java`, and `check_sdk_coverage.py` (which enforces parity across all 98 required operations).
