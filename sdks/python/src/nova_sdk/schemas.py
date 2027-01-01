"""Typed response models for the Nova API.

AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_python_models.py.
Do not edit by hand; run the script to regenerate.

Every field is optional so that older/newer servers never break parsing;
the complete payload is always available as ``model.raw``.
"""

from __future__ import annotations

from dataclasses import dataclass
from typing import Any, ClassVar

from nova_sdk._model_base import NovaModel

__all__ = [
    "AITemplateGenerateResponse",
    "AITemplatePlaceholder",
    "APIKey",
    "APIKeyCreate",
    "AccessLog",
    "AccessLogSummary",
    "AssetFolder",
    "AuditEvent",
    "CampaignCreateUpdate",
    "CampaignCustomGroupResponse",
    "CampaignCustomGroupRow",
    "CampaignList",
    "CampaignSummaryRow",
    "ChangePasswordResponse",
    "Contact",
    "ContactActivity",
    "ContactGroup",
    "ContactSummary",
    "DashboardAnalytics",
    "DeliveryEvent",
    "EmailLog",
    "EmailOverview",
    "EmailPreview",
    "ForgotPasswordResponse",
    "HealthCheckResponse",
    "InlineCampaignTemplate",
    "InvitationCreate",
    "Login",
    "Logout",
    "MediaAsset",
    "Membership",
    "MembershipCreate",
    "MembershipUpdate",
    "ProviderConfiguration",
    "ProviderConfigurationCreateUpdate",
    "ProviderType",
    "RecentFailedMessage",
    "ResetPasswordResponse",
    "ScheduleSummaryRow",
    "ScheduledEmail",
    "ScheduledWhatsAppMessage",
    "Sender",
    "StatusBreakdown",
    "Template",
    "TemplatePlaceholder",
    "TemplateRender",
    "TemplateRenderResult",
    "Tenant",
    "TenantCreate",
    "TenantMembershipSummary",
    "TenantUpdate",
    "TokenRefresh",
    "TransactionalNotification",
    "UnifiedScheduledItem",
    "UpdateScheduledEmail",
    "User",
    "UserMe",
    "UserRegister",
    "ValidateResetTokenResponse",
    "WebhookEndpoint",
    "WebhookEndpointCreateUpdate",
    "WebhookEventChoice",
    "WhatsAppAcceptedByMetaKPI",
    "WhatsAppAnalyticsResponse",
    "WhatsAppCampaign",
    "WhatsAppCampaignCardDetail",
    "WhatsAppCampaignDashboard",
    "WhatsAppCampaignDashboardCards",
    "WhatsAppCampaignSession",
    "WhatsAppCampaignSessionSummaryRow",
    "WhatsAppCampaignSummaryRow",
    "WhatsAppCannedReply",
    "WhatsAppConversation",
    "WhatsAppDashboardCardDetail",
    "WhatsAppDashboardCardRecord",
    "WhatsAppDeliveredKPI",
    "WhatsAppIntegration",
    "WhatsAppIntegrationCreateUpdate",
    "WhatsAppMessageLog",
    "WhatsAppMessageOverview",
    "WhatsAppReadKPI",
    "WhatsAppScheduleSummaryRow",
    "WhatsAppSentKPI",
    "WhatsAppStatusBreakdown",
    "WhatsAppTemplate",
    "WhatsAppTrendPoint",
    "WhatsAppWebhookEvent",
]


@dataclass(eq=False)
class AITemplateGenerateResponse(NovaModel):
    """AITemplateGenerateResponse response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "placeholders": ("AITemplatePlaceholder", True),
        "saved_template": ("Template", False),
    }

    name: str | None = None
    subject: str | None = None
    html_content: str | None = None
    text_content: str | None = None
    action_types: list[str] | None = None
    placeholders: list[AITemplatePlaceholder] | None = None
    design_config: dict[str, Any] | None = None
    saved_template: Template | None = None
    usage: dict[str, Any] | None = None


@dataclass(eq=False)
class AITemplatePlaceholder(NovaModel):
    """AITemplatePlaceholder response model."""

    name: str | None = None
    default_value: str | None = None
    is_required: bool | None = None
    description: str | None = None


@dataclass(eq=False)
class APIKey(NovaModel):
    """Serializer for listing and reading user API Key records (without exposing raw secret key)."""

    id: str | None = None
    name: str | None = None
    key_prefix: str | None = None
    is_active: bool | None = None
    created_at: str | None = None
    expires_at: str | None = None
    last_used_at: str | None = None


@dataclass(eq=False)
class APIKeyCreate(NovaModel):
    """Serializer for creating a new API Key for the authenticated user."""

    id: str | None = None
    name: str | None = None
    key_prefix: str | None = None
    api_key: str | None = None
    is_active: bool | None = None
    expires_at: str | None = None
    created_at: str | None = None


@dataclass(eq=False)
class AccessLog(NovaModel):
    """Read-only serializer for access log entries."""

    id: str | None = None
    workspace_name: str | None = None
    user: str | None = None
    user_email: str | None = None
    user_name: str | None = None
    created_by: str | None = None
    client_code: str | None = None
    category: str | None = None
    category_display: str | None = None
    action: str | None = None
    description: str | None = None
    http_method: str | None = None
    path: str | None = None
    query_string: str | None = None
    status_code: int | None = None
    ip_address: str | None = None
    user_agent: str | None = None
    resource_type: str | None = None
    resource_id: str | None = None
    response_time_ms: int | None = None
    metadata: Any | None = None
    created_at: str | None = None


@dataclass(eq=False)
class AccessLogSummary(NovaModel):
    """Compact serializer for access log list views."""

    id: str | None = None
    workspace_name: str | None = None
    ip_address: str | None = None
    client_code: str | None = None
    action: str | None = None
    created_by: str | None = None
    created_at: str | None = None
    category: str | None = None
    category_display: str | None = None
    http_method: str | None = None
    path: str | None = None
    status_code: int | None = None
    response_time_ms: int | None = None


@dataclass(eq=False)
class AssetFolder(NovaModel):
    """AssetFolder response model."""

    id: str | None = None
    name: str | None = None
    slug: str | None = None
    file_count: int | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class AuditEvent(NovaModel):
    """Serializer for the existing AuditEvent model."""

    id: str | None = None
    user: str | None = None
    user_email: str | None = None
    action: str | None = None
    resource_type: str | None = None
    resource_id: str | None = None
    changes: Any | None = None
    ip_address: str | None = None
    created_at: str | None = None


@dataclass(eq=False)
class CampaignCreateUpdate(NovaModel):
    """Create or update a Campaign. Supports selecting an existing template (`template_id`)"""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "new_template": ("InlineCampaignTemplate", False),
    }

    name: str | None = None
    description: str | None = None
    status: str | None = None
    template_id: str | None = None
    new_template: InlineCampaignTemplate | None = None
    contact_group_id: str | None = None
    contact_ids: list[str] | None = None
    subject: str | None = None
    sender_email: str | None = None
    sender_name: str | None = None
    variables: dict[str, Any] | None = None


@dataclass(eq=False)
class CampaignCustomGroupResponse(NovaModel):
    """CampaignCustomGroupResponse response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "rows": ("CampaignCustomGroupRow", True),
    }

    campaign_id: str | None = None
    campaign_name: str | None = None
    template_id: str | None = None
    template_name: str | None = None
    file_name: str | None = None
    custom_group_file_name: str | None = None
    updated_at: str | None = None
    is_campaign_only: bool | None = None
    added_to_main_contacts: bool | None = None
    headers: list[str] | None = None
    rows: list[CampaignCustomGroupRow] | None = None
    variables: list[dict[str, Any]] | None = None
    export_columns: list[str] | None = None
    recipients_count: int | None = None
    records: list[dict[str, Any]] | None = None
    export_template_url: str | None = None
    uploaded_count: int | None = None
    errors: list[dict[str, Any]] | None = None
    message: str | None = None


@dataclass(eq=False)
class CampaignCustomGroupRow(NovaModel):
    """CampaignCustomGroupRow response model."""

    id: str | None = None
    email: str | None = None
    variables: dict[str, Any] | None = None


@dataclass(eq=False)
class CampaignList(NovaModel):
    """Serializer for Campaign table rows & basic representation:"""

    id: str | None = None
    name: str | None = None
    description: str | None = None
    status: str | None = None
    template_id: str | None = None
    template_name: str | None = None
    contact_group_id: str | None = None
    contact_group_name: str | None = None
    custom_group_file_name: str | None = None
    custom_group_contacts_count: int | None = None
    linked_contacts_count: int | None = None
    sent_emails_count: int | None = None
    subject: str | None = None
    sender_email: str | None = None
    sender_name: str | None = None
    variables: Any | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    last_sent_at: str | None = None
    last_edited: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class CampaignSummaryRow(NovaModel):
    """CampaignSummaryRow response model."""

    id: str | None = None
    campaign_id: str | None = None
    campaign_name: str | None = None
    name: str | None = None
    status: str | None = None
    mapped_contacts_count: int | None = None
    emails_sent_count: int | None = None
    last_email_sent_on: str | None = None
    updated_at: str | None = None
    view_campaign_url: str | None = None


@dataclass(eq=False)
class ChangePasswordResponse(NovaModel):
    """ChangePasswordResponse response model."""

    detail: str | None = None
    message: str | None = None


@dataclass(eq=False)
class Contact(NovaModel):
    """Contact response model."""

    id: str | None = None
    user_id: str | None = None
    contact_id_str: str | None = None
    username: str | None = None
    email: str | None = None
    first_name: str | None = None
    last_name: str | None = None
    country_code: str | None = None
    phone_number: str | None = None
    mobile_number: str | None = None
    timezone: str | None = None
    status: str | None = None
    whatsapp_opt_in: bool | None = None
    whatsapp_opted_out_at: str | None = None
    metadata: Any | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class ContactActivity(NovaModel):
    """ContactActivity response model."""

    id: str | None = None
    title: str | None = None
    subject: str | None = None
    status: str | None = None
    timestamp: str | None = None


@dataclass(eq=False)
class ContactGroup(NovaModel):
    """ContactGroup response model."""

    id: str | None = None
    name: str | None = None
    description: str | None = None
    contacts: list[str] | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class ContactSummary(NovaModel):
    """ContactSummary response model."""

    id: str | None = None
    user_id: str | None = None
    contact_id_str: str | None = None
    username: str | None = None
    email: str | None = None
    first_name: str | None = None
    last_name: str | None = None
    country_code: str | None = None
    phone_number: str | None = None
    mobile_number: str | None = None
    timezone: str | None = None
    status: str | None = None
    created_at: str | None = None


@dataclass(eq=False)
class DashboardAnalytics(NovaModel):
    """DashboardAnalytics response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "email_overview": ("EmailOverview", False),
        "status_breakdown": ("StatusBreakdown", False),
        "schedule_summary": ("ScheduleSummaryRow", True),
        "campaign_summary": ("CampaignSummaryRow", True),
        "recently_added_contacts": ("ContactSummary", True),
        "recently_failed_messages": ("RecentFailedMessage", True),
    }

    total_contacts: int | None = None
    new_contacts: int | None = None
    email_overview: EmailOverview | None = None
    status_breakdown: StatusBreakdown | None = None
    engagement_trends: dict[str, Any] | None = None
    schedule_summary: list[ScheduleSummaryRow] | None = None
    campaign_summary: list[CampaignSummaryRow] | None = None
    recently_added_contacts: list[ContactSummary] | None = None
    recently_failed_messages: list[RecentFailedMessage] | None = None


@dataclass(eq=False)
class DeliveryEvent(NovaModel):
    """DeliveryEvent response model."""

    id: str | None = None
    email_message: str | None = None
    event_type: str | None = None
    provider_event_id: str | None = None
    raw_payload: Any | None = None
    created_at: str | None = None


@dataclass(eq=False)
class EmailLog(NovaModel):
    """EmailLog response model."""

    id: str | None = None
    message_id: str | None = None
    sender_name: str | None = None
    sender_email: str | None = None
    receiver_name: str | None = None
    receiver_email: str | None = None
    template_name: str | None = None
    subject: str | None = None
    note: str | None = None
    failure_reason: str | None = None
    status: str | None = None
    attachments: list[dict[str, Any]] | None = None
    created_at: str | None = None


@dataclass(eq=False)
class EmailOverview(NovaModel):
    """EmailOverview response model."""

    total_email: int | None = None
    total_attempted: int | None = None
    sent: int | None = None
    delivered: int | None = None
    sent_unconfirmed: int | None = None
    opened: int | None = None
    clicked: int | None = None
    unique_opened: int | None = None
    unique_clicked: int | None = None
    bounced: int | None = None
    complaint: int | None = None
    failed: int | None = None
    pending: int | None = None


@dataclass(eq=False)
class EmailPreview(NovaModel):
    """EmailPreview response model."""

    id: str | None = None
    message_id: str | None = None
    sender_name: str | None = None
    sender_email: str | None = None
    receiver_name: str | None = None
    receiver_email: str | None = None
    template_name: str | None = None
    subject: str | None = None
    note: str | None = None
    failure_reason: str | None = None
    status: str | None = None
    attachments: list[dict[str, Any]] | None = None
    created_at: str | None = None
    html_content: str | None = None
    text_content: str | None = None
    metadata: Any | None = None


@dataclass(eq=False)
class ForgotPasswordResponse(NovaModel):
    """ForgotPasswordResponse response model."""

    detail: str | None = None
    message: str | None = None


@dataclass(eq=False)
class HealthCheckResponse(NovaModel):
    """HealthCheckResponse response model."""

    status: str | None = None
    database: str | None = None


@dataclass(eq=False)
class InlineCampaignTemplate(NovaModel):
    """Inline HTML template creation payload during Campaign creation or template linking."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "placeholders": ("TemplatePlaceholder", True),
    }

    layout_key: str | None = None
    name: str | None = None
    subject: str | None = None
    description: str | None = None
    html_content: str | None = None
    text_content: str | None = None
    action_types: list[str] | None = None
    design_config: dict[str, Any] | None = None
    placeholders: list[TemplatePlaceholder] | None = None


@dataclass(eq=False)
class InvitationCreate(NovaModel):
    """InvitationCreate response model."""

    role: str | None = None


@dataclass(eq=False)
class Login(NovaModel):
    """Login response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "user": ("User", False),
        "tenants": ("TenantMembershipSummary", True),
    }

    access: str | None = None
    refresh: str | None = None
    user: User | None = None
    tenants: list[TenantMembershipSummary] | None = None


@dataclass(eq=False)
class Logout(NovaModel):
    """Logout response model."""

    refresh: str | None = None
    message: str | None = None


@dataclass(eq=False)
class MediaAsset(NovaModel):
    """MediaAsset response model."""

    id: str | None = None
    folder: str | None = None
    folder_name: str | None = None
    name: str | None = None
    file: str | None = None
    file_size: int | None = None
    formatted_file_size: str | None = None
    mime_type: str | None = None
    public_url: str | None = None
    template_url: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class Membership(NovaModel):
    """Membership response model."""

    id: str | None = None
    user_id: str | None = None
    user_email: str | None = None
    user_first_name: str | None = None
    user_last_name: str | None = None
    role: str | None = None
    status: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class MembershipCreate(NovaModel):
    """MembershipCreate response model."""

    role: str | None = None
    status: str | None = None


@dataclass(eq=False)
class MembershipUpdate(NovaModel):
    """MembershipUpdate response model."""

    role: str | None = None
    status: str | None = None


@dataclass(eq=False)
class ProviderConfiguration(NovaModel):
    """ProviderConfiguration response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "senders": ("Sender", True),
    }

    id: str | None = None
    name: str | None = None
    provider_type: str | None = None
    senders: list[Sender] | None = None
    smtp_host: str | None = None
    smtp_port: int | None = None
    tls_enabled: bool | None = None
    authentication_type: str | None = None
    smtp_user: str | None = None
    has_password: bool | None = None
    aws_region: str | None = None
    aws_access_key_id: str | None = None
    has_secret_key: bool | None = None
    rate_limit_per_minute: int | None = None
    is_active: bool | None = None
    priority: int | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class ProviderConfigurationCreateUpdate(NovaModel):
    """ProviderConfigurationCreateUpdate response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "senders": ("Sender", True),
    }

    id: str | None = None
    name: str | None = None
    provider_type: str | None = None
    senders: list[Sender] | None = None
    smtp_host: str | None = None
    smtp_port: int | None = None
    tls_enabled: bool | None = None
    authentication_type: str | None = None
    smtp_user: str | None = None
    aws_region: str | None = None
    aws_access_key_id: str | None = None
    rate_limit_per_minute: int | None = None
    is_active: bool | None = None
    priority: int | None = None
    encrypted_credentials: Any | None = None


@dataclass(eq=False)
class ProviderType(NovaModel):
    """ProviderType response model."""

    key: str | None = None
    label: str | None = None
    description: str | None = None


@dataclass(eq=False)
class RecentFailedMessage(NovaModel):
    """RecentFailedMessage response model."""

    id: str | None = None
    recipient_email: str | None = None
    subject: str | None = None
    status: str | None = None
    failure_reason: str | None = None
    metadata: Any | None = None
    created_at: str | None = None


@dataclass(eq=False)
class ResetPasswordResponse(NovaModel):
    """ResetPasswordResponse response model."""

    detail: str | None = None
    message: str | None = None


@dataclass(eq=False)
class ScheduleSummaryRow(NovaModel):
    """ScheduleSummaryRow response model."""

    id: str | None = None
    campaign_id: str | None = None
    campaign_name: str | None = None
    contact_group_id: str | None = None
    contact_group_name: str | None = None
    contacts_count: int | None = None
    scheduled_at: str | None = None
    status: str | None = None
    view_schedule_url: str | None = None


@dataclass(eq=False)
class ScheduledEmail(NovaModel):
    """ScheduledEmail response model."""

    id: str | None = None
    recipient_name: str | None = None
    recipient_email: str | None = None
    sender_name: str | None = None
    sender_email: str | None = None
    subject: str | None = None
    html_content: str | None = None
    text_content: str | None = None
    template: str | None = None
    template_name: str | None = None
    template_version: str | None = None
    provider: str | None = None
    provider_name: str | None = None
    provider_type: str | None = None
    variables: Any | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    status: str | None = None
    created_by: str | None = None
    created_by_email: str | None = None
    sent_at: str | None = None
    failure_reason: str | None = None
    email_message: str | None = None
    email_message_code: str | None = None
    idempotency_key: str | None = None
    attachments: list[dict[str, Any]] | None = None
    created_at: str | None = None
    updated_at: str | None = None
    metadata: Any | None = None


@dataclass(eq=False)
class ScheduledWhatsAppMessage(NovaModel):
    """DRF serializer mixin validating cron_expression, recurrence, and timezone."""

    id: str | None = None
    integration: str | None = None
    contact: str | None = None
    template: str | None = None
    recipient_phone: str | None = None
    message_type: str | None = None
    body: str | None = None
    template_name: str | None = None
    language_code: str | None = None
    variables: Any | None = None
    media_url: str | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    status: str | None = None
    message_log: str | None = None
    failure_reason: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class Sender(NovaModel):
    """Sender response model."""

    name: str | None = None
    email: str | None = None
    is_default: bool | None = None


@dataclass(eq=False)
class StatusBreakdown(NovaModel):
    """StatusBreakdown response model."""

    delivered: int | None = None
    sent_unconfirmed: int | None = None
    bounced: int | None = None
    other_failed: int | None = None
    processing: int | None = None


@dataclass(eq=False)
class Template(NovaModel):
    """Template response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "placeholders": ("TemplatePlaceholder", True),
    }

    id: str | None = None
    name: str | None = None
    slug: str | None = None
    subject: str | None = None
    description: str | None = None
    status: str | None = None
    action_types: Any | None = None
    design_config: Any | None = None
    html_content: str | None = None
    text_content: str | None = None
    placeholders: list[TemplatePlaceholder] | None = None
    attachments: list[dict[str, Any]] | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class TemplatePlaceholder(NovaModel):
    """TemplatePlaceholder response model."""

    id: int | None = None
    name: str | None = None
    default_value: str | None = None
    is_required: bool | None = None


@dataclass(eq=False)
class TemplateRender(NovaModel):
    """TemplateRender response model."""

    variables: dict[str, Any] | None = None


@dataclass(eq=False)
class TemplateRenderResult(NovaModel):
    """Rendered subject and HTML of a template."""

    subject: str | None = None
    html_content: str | None = None


@dataclass(eq=False)
class Tenant(NovaModel):
    """Tenant response model."""

    id: str | None = None
    name: str | None = None
    slug: str | None = None
    website: str | None = None
    logo_url: str | None = None
    status: str | None = None
    is_active: bool | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class TenantCreate(NovaModel):
    """TenantCreate response model."""

    id: str | None = None
    name: str | None = None
    slug: str | None = None
    website: str | None = None
    logo_url: str | None = None
    status: str | None = None


@dataclass(eq=False)
class TenantMembershipSummary(NovaModel):
    """TenantMembershipSummary response model."""

    id: str | None = None
    name: str | None = None
    slug: str | None = None
    website: str | None = None
    logo_url: str | None = None
    role: str | None = None


@dataclass(eq=False)
class TenantUpdate(NovaModel):
    """TenantUpdate response model."""

    name: str | None = None
    website: str | None = None
    logo_url: str | None = None
    status: str | None = None


@dataclass(eq=False)
class TokenRefresh(NovaModel):
    """TokenRefresh response model."""

    access: str | None = None
    refresh: str | None = None


@dataclass(eq=False)
class TransactionalNotification(NovaModel):
    """TransactionalNotification response model."""

    id: str | None = None
    display_id: str | None = None
    name: str | None = None
    api_identifier: str | None = None
    template_id: str | None = None
    template_name: str | None = None
    description: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class UnifiedScheduledItem(NovaModel):
    """UnifiedScheduledItem response model."""

    id: str | None = None
    channel: str | None = None
    item_type: str | None = None
    title: str | None = None
    campaign_id: str | None = None
    campaign_name: str | None = None
    recipient: str | None = None
    contact_group_name: str | None = None
    contacts_count: int | None = None
    status: str | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    created_at: str | None = None


@dataclass(eq=False)
class UpdateScheduledEmail(NovaModel):
    """DRF serializer mixin validating cron_expression, recurrence, and timezone."""

    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    recipient_name: str | None = None
    recipient_email: str | None = None
    sender_name: str | None = None
    sender_email: str | None = None
    subject: str | None = None
    html_content: str | None = None
    text_content: str | None = None
    variables: Any | None = None
    provider_id: str | None = None


@dataclass(eq=False)
class User(NovaModel):
    """User response model."""

    id: str | None = None
    email: str | None = None
    username: str | None = None
    first_name: str | None = None
    last_name: str | None = None
    is_active: bool | None = None
    is_staff: bool | None = None
    is_superuser: bool | None = None
    must_change_password: bool | None = None
    created_at: str | None = None


@dataclass(eq=False)
class UserMe(NovaModel):
    """UserMe response model."""

    id: str | None = None
    email: str | None = None
    username: str | None = None
    first_name: str | None = None
    last_name: str | None = None
    is_active: bool | None = None
    is_staff: bool | None = None
    is_superuser: bool | None = None
    must_change_password: bool | None = None
    created_at: str | None = None
    tenants: list[dict[str, Any]] | None = None
    current_tenant: dict[str, Any] | None = None
    current_role: str | None = None


@dataclass(eq=False)
class UserRegister(NovaModel):
    """UserRegister response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "user": ("User", False),
        "tenants": ("TenantMembershipSummary", True),
    }

    access: str | None = None
    refresh: str | None = None
    user: User | None = None
    tenants: list[TenantMembershipSummary] | None = None


@dataclass(eq=False)
class ValidateResetTokenResponse(NovaModel):
    """ValidateResetTokenResponse response model."""

    valid: bool | None = None
    detail: str | None = None


@dataclass(eq=False)
class WebhookEndpoint(NovaModel):
    """WebhookEndpoint response model."""

    id: str | None = None
    name: str | None = None
    url: str | None = None
    secret: str | None = None
    secret_masked: str | None = None
    events: Any | None = None
    is_active: bool | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WebhookEndpointCreateUpdate(NovaModel):
    """WebhookEndpointCreateUpdate response model."""

    id: str | None = None
    name: str | None = None
    url: str | None = None
    events: list[str] | None = None
    is_active: bool | None = None
    secret: str | None = None
    secret_masked: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WebhookEventChoice(NovaModel):
    """WebhookEventChoice response model."""

    key: str | None = None
    label: str | None = None


@dataclass(eq=False)
class WhatsAppAcceptedByMetaKPI(NovaModel):
    """WhatsAppAcceptedByMetaKPI response model."""

    accepted_by_meta_pct: float | None = None
    accepted_count: int | None = None
    total_triggered: int | None = None
    failed_count: int | None = None
    pending_count: int | None = None


@dataclass(eq=False)
class WhatsAppAnalyticsResponse(NovaModel):
    """WhatsAppAnalyticsResponse response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "message_overview": ("WhatsAppMessageOverview", False),
        "status_breakdown": ("WhatsAppStatusBreakdown", False),
        "trends": ("WhatsAppTrendPoint", True),
        "engagement_trends": ("WhatsAppTrendPoint", True),
        "campaign_summary": ("WhatsAppCampaignSummaryRow", True),
        "schedule_summary": ("WhatsAppScheduleSummaryRow", True),
    }

    total_contacts: int | None = None
    whatsapp_opted_in_contacts: int | None = None
    total_messages: int | None = None
    sent_count: int | None = None
    delivered_count: int | None = None
    read_count: int | None = None
    failed_count: int | None = None
    accepted_rate: float | None = None
    delivery_rate: float | None = None
    read_rate: float | None = None
    kpi_descriptions: dict[str, Any] | None = None
    message_overview: WhatsAppMessageOverview | None = None
    status_breakdown: WhatsAppStatusBreakdown | None = None
    trends: list[WhatsAppTrendPoint] | None = None
    engagement_trends: list[WhatsAppTrendPoint] | None = None
    trends_totals: dict[str, Any] | None = None
    campaign_summary: list[WhatsAppCampaignSummaryRow] | None = None
    schedule_summary: list[WhatsAppScheduleSummaryRow] | None = None
    recent_failed_messages: list[dict[str, Any]] | None = None


@dataclass(eq=False)
class WhatsAppCampaign(NovaModel):
    """DRF serializer mixin validating cron_expression, recurrence, and timezone."""

    id: str | None = None
    name: str | None = None
    description: str | None = None
    status: str | None = None
    integration: str | None = None
    template: str | None = None
    template_name: str | None = None
    contact_group: str | None = None
    contact_group_name: str | None = None
    group_name: str | None = None
    contacts: list[str] | None = None
    contact_count: int | None = None
    mapped_contacts_count: int | None = None
    sent_count: int | None = None
    delivered_count: int | None = None
    read_count: int | None = None
    failed_count: int | None = None
    message_type: str | None = None
    body_text: str | None = None
    variables: Any | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    last_sent_at: str | None = None
    created_by: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppCampaignCardDetail(NovaModel):
    """WhatsAppCampaignCardDetail response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "sessions": ("WhatsAppCampaignSessionSummaryRow", True),
    }

    campaign_id: str | None = None
    campaign_name: str | None = None
    card_type: str | None = None
    title: str | None = None
    description: str | None = None
    total: int | None = None
    pagination: dict[str, Any] | None = None
    sessions: list[WhatsAppCampaignSessionSummaryRow] | None = None
    records: list[dict[str, Any]] | None = None
    export_url: str | None = None
    export_csv_url: str | None = None
    export_pdf_url: str | None = None


@dataclass(eq=False)
class WhatsAppCampaignDashboard(NovaModel):
    """WhatsAppCampaignDashboard response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "cards": ("WhatsAppCampaignDashboardCards", False),
        "sessions": ("WhatsAppCampaignSessionSummaryRow", True),
    }

    id: str | None = None
    name: str | None = None
    description: str | None = None
    status: str | None = None
    message_type: str | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    last_sent_at: str | None = None
    created_at: str | None = None
    updated_at: str | None = None
    integration: dict[str, Any] | None = None
    template: dict[str, Any] | None = None
    contact_group: dict[str, Any] | None = None
    cards: WhatsAppCampaignDashboardCards | None = None
    kpi_endpoints: dict[str, Any] | None = None
    sessions: list[WhatsAppCampaignSessionSummaryRow] | None = None


@dataclass(eq=False)
class WhatsAppCampaignDashboardCards(NovaModel):
    """WhatsAppCampaignDashboardCards response model."""

    contacts_linked_count: int | None = None
    eligible_contacts_count: int | None = None
    suppressed_contacts_count: int | None = None
    estimated_recipients: int | None = None
    messages_sent_count: int | None = None
    delivered_count: int | None = None
    read_count: int | None = None
    failed_count: int | None = None
    delivery_rate_pct: float | None = None
    read_rate_pct: float | None = None
    last_message_sent_on: str | None = None
    status: str | None = None


@dataclass(eq=False)
class WhatsAppCampaignSession(NovaModel):
    """WhatsAppCampaignSession response model."""

    id: str | None = None
    campaign: str | None = None
    session_number: int | None = None
    status: str | None = None
    template: str | None = None
    contact_group: str | None = None
    contact_group_name: str | None = None
    audience_segment: str | None = None
    total_recipients: int | None = None
    sent_count: int | None = None
    delivered_count: int | None = None
    read_count: int | None = None
    failed_count: int | None = None
    scheduled_at: str | None = None
    cron_expression: str | None = None
    recurrence: str | None = None
    timezone: str | None = None
    sent_at: str | None = None
    created_at: str | None = None


@dataclass(eq=False)
class WhatsAppCampaignSessionSummaryRow(NovaModel):
    """WhatsAppCampaignSessionSummaryRow response model."""

    id: str | None = None
    session_id: str | None = None
    session_number: int | None = None
    status: str | None = None
    contact_group_id: str | None = None
    contact_group_name: str | None = None
    audience_segment: str | None = None
    total_recipients: int | None = None
    sent_count: int | None = None
    delivered_count: int | None = None
    read_count: int | None = None
    failed_count: int | None = None
    scheduled_at: str | None = None
    sent_at: str | None = None
    created_at: str | None = None
    timestamp: str | None = None
    export_url: str | None = None
    export_csv_url: str | None = None
    export_pdf_url: str | None = None


@dataclass(eq=False)
class WhatsAppCampaignSummaryRow(NovaModel):
    """WhatsAppCampaignSummaryRow response model."""

    id: str | None = None
    campaign_id: str | None = None
    name: str | None = None
    campaign_name: str | None = None
    status: str | None = None
    message_type: str | None = None
    mapped_contacts: int | None = None
    mapped_contacts_count: int | None = None
    messages_sent: int | None = None
    messages_sent_count: int | None = None
    last_sent_at: str | None = None
    created_at: str | None = None
    view_campaign_url: str | None = None


@dataclass(eq=False)
class WhatsAppCannedReply(NovaModel):
    """WhatsAppCannedReply response model."""

    id: str | None = None
    title: str | None = None
    shortcut: str | None = None
    body: str | None = None
    category: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppConversation(NovaModel):
    """WhatsAppConversation response model."""

    id: str | None = None
    integration: str | None = None
    contact: str | None = None
    contact_name: str | None = None
    contact_phone: str | None = None
    status: str | None = None
    assigned_to: str | None = None
    last_message_at: str | None = None
    last_inbound_at: str | None = None
    is_24h_window_open: bool | None = None
    window_expires_at: str | None = None
    unread_count: int | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppDashboardCardDetail(NovaModel):
    """WhatsAppDashboardCardDetail response model."""

    _nested: ClassVar[dict[str, tuple[str, bool]]] = {
        "records": ("WhatsAppDashboardCardRecord", True),
    }

    card_type: str | None = None
    title: str | None = None
    description: str | None = None
    range: str | None = None
    total: int | None = None
    pagination: dict[str, Any] | None = None
    summary: dict[str, Any] | None = None
    export_csv_url: str | None = None
    export_pdf_url: str | None = None
    records: list[WhatsAppDashboardCardRecord] | None = None


@dataclass(eq=False)
class WhatsAppDashboardCardRecord(NovaModel):
    """WhatsAppDashboardCardRecord response model."""

    id: str | None = None
    contact_id: str | None = None
    recipient: str | None = None
    recipient_phone: str | None = None
    recipient_name: str | None = None
    template_or_code: str | None = None
    template_name: str | None = None
    message_code: str | None = None
    sent_by_number: str | None = None
    status: str | None = None
    meta_message_id: str | None = None
    delivered_at: str | None = None
    read_at: str | None = None
    timestamp: str | None = None


@dataclass(eq=False)
class WhatsAppDeliveredKPI(NovaModel):
    """WhatsAppDeliveredKPI response model."""

    delivered_count: int | None = None
    delivery_rate_pct: float | None = None
    sent_count: int | None = None


@dataclass(eq=False)
class WhatsAppIntegration(NovaModel):
    """Read serializer masking all encrypted Meta credentials."""

    id: str | None = None
    name: str | None = None
    phone_number_id: str | None = None
    waba_id: str | None = None
    display_phone_number: str | None = None
    api_version: str | None = None
    transport_mode: str | None = None
    has_access_token: bool | None = None
    masked_access_token: str | None = None
    has_app_secret: bool | None = None
    masked_app_secret: str | None = None
    has_webhook_verify_token: bool | None = None
    is_active: bool | None = None
    is_default: bool | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppIntegrationCreateUpdate(NovaModel):
    """WhatsAppIntegrationCreateUpdate response model."""

    id: str | None = None
    name: str | None = None
    phone_number_id: str | None = None
    waba_id: str | None = None
    display_phone_number: str | None = None
    api_version: str | None = None
    transport_mode: str | None = None
    is_active: bool | None = None
    is_default: bool | None = None


@dataclass(eq=False)
class WhatsAppMessageLog(NovaModel):
    """WhatsAppMessageLog response model."""

    id: str | None = None
    message_code: str | None = None
    integration: str | None = None
    contact: str | None = None
    contact_email: str | None = None
    template: str | None = None
    campaign_session: str | None = None
    conversation: str | None = None
    media_asset: str | None = None
    media_url: str | None = None
    direction: str | None = None
    recipient_phone: str | None = None
    message_type: str | None = None
    body: str | None = None
    template_name: str | None = None
    language_code: str | None = None
    variables: Any | None = None
    meta_message_id: str | None = None
    idempotency_key: str | None = None
    status: str | None = None
    delivered_at: str | None = None
    read_at: str | None = None
    response_payload: Any | None = None
    error_message: str | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppMessageOverview(NovaModel):
    """WhatsAppMessageOverview response model."""

    total_outbound: int | None = None
    total_triggered: int | None = None
    accepted_by_meta_pct: float | None = None
    sent: int | None = None
    delivered: int | None = None
    read: int | None = None
    failed: int | None = None
    pending: int | None = None
    inbound_received: int | None = None
    delivery_rate_pct: float | None = None
    read_rate_pct: float | None = None


@dataclass(eq=False)
class WhatsAppReadKPI(NovaModel):
    """WhatsAppReadKPI response model."""

    read_count: int | None = None
    read_rate_pct: float | None = None
    delivered_count: int | None = None


@dataclass(eq=False)
class WhatsAppScheduleSummaryRow(NovaModel):
    """WhatsAppScheduleSummaryRow response model."""

    id: str | None = None
    campaign_id: str | None = None
    campaign_name: str | None = None
    contact_group_id: str | None = None
    contact_group_name: str | None = None
    contacts_count: int | None = None
    scheduled_at: str | None = None
    status: str | None = None
    view_schedule_url: str | None = None


@dataclass(eq=False)
class WhatsAppSentKPI(NovaModel):
    """WhatsAppSentKPI response model."""

    sent_count: int | None = None
    total_outbound: int | None = None


@dataclass(eq=False)
class WhatsAppStatusBreakdown(NovaModel):
    """WhatsAppStatusBreakdown response model."""

    total_messages: int | None = None
    sent: int | None = None
    delivered: int | None = None
    read: int | None = None
    sent_unconfirmed: int | None = None
    not_delivered: int | None = None
    failed: int | None = None
    pending: int | None = None
    sent_pct: float | None = None
    not_delivered_pct: float | None = None
    synced_at: str | None = None


@dataclass(eq=False)
class WhatsAppTemplate(NovaModel):
    """WhatsAppTemplate response model."""

    id: str | None = None
    integration: str | None = None
    name: str | None = None
    category: str | None = None
    language_code: str | None = None
    status: str | None = None
    header_type: str | None = None
    header_text: str | None = None
    media_asset: str | None = None
    header_media_url: str | None = None
    body_text: str | None = None
    footer_text: str | None = None
    buttons: Any | None = None
    sample_variables: Any | None = None
    meta_template_id: str | None = None
    rejection_reason: str | None = None
    is_active: bool | None = None
    created_at: str | None = None
    updated_at: str | None = None


@dataclass(eq=False)
class WhatsAppTrendPoint(NovaModel):
    """WhatsAppTrendPoint response model."""

    date: str | None = None
    total: int | None = None
    sent: int | None = None
    delivered: int | None = None
    read: int | None = None
    failed: int | None = None


@dataclass(eq=False)
class WhatsAppWebhookEvent(NovaModel):
    """WhatsAppWebhookEvent response model."""

    id: str | None = None
    integration: str | None = None
    event_type: str | None = None
    phone_number_id: str | None = None
    payload: Any | None = None
    status: str | None = None
    error_message: str | None = None
    processed_at: str | None = None
    created_at: str | None = None
