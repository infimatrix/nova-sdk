/**
 * Nova API types.
 *
 * AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_ts_types.py.
 * Do not edit by hand; run the script to regenerate.
 */

/** A file payload accepted by upload endpoints. */
export type Binary = Blob | Uint8Array | ArrayBuffer;

export interface AITemplateGenerateRequestRequest {
  /** Natural-language description of the desired email template. */
  prompt: string;
  /**
   * Tone of voice for the generated email copy.
   * * `professional` - Professional
   * * `friendly` - Friendly
   * * `formal` - Formal
   * * `casual` - Casual
   * * `urgent` - Urgent
   * * `persuasive` - Persuasive
   * * `informative` - Informative
   */
  tone?: ToneEnum;
  /** Target language code (e.g. 'en', 'es', 'fr', 'de'). */
  language?: string;
  /** Target audience or demographic (e.g. 'Enterprise buyers', 'New signups'). */
  target_audience?: string;
  /** Category tags for the template (e.g. ['Onboarding', 'Transactional']). */
  action_types?: string[];
  /** Whether to extract and include dynamic variable placeholders. */
  include_placeholders?: boolean;
  /** Whether to immediately persist the generated template as a DRAFT. */
  save_as_draft?: boolean;
  /** Optional custom name override for the generated template. */
  template_name?: string;
}

export interface AITemplateGenerateResponse {
  /** Generated or provided template name. */
  name: string;
  /** Generated email subject line. */
  subject: string;
  /** Sanitized, responsive HTML email body. */
  html_content: string;
  /** Plain-text alternative email body. */
  text_content: string;
  /** Suggested category tags for the template. */
  action_types: string[];
  /** Dynamic variable placeholders discovered or defined for the template. */
  placeholders: AITemplatePlaceholder[];
  /** Suggested styling and color palette settings. */
  design_config?: Record<string, unknown>;
  /** Persisted Template entity if save_as_draft was True, else null. */
  saved_template?: Template | null;
  /** Metadata regarding the generation provider and token usage. */
  usage?: Record<string, unknown>;
}

export interface AITemplatePlaceholder {
  name: string;
  default_value?: string;
  is_required?: boolean;
  description?: string;
}

/** Serializer for listing and reading user API Key records (without exposing raw secret key). */
export interface APIKey {
  id: string;
  name: string;
  key_prefix: string;
  is_active: boolean;
  created_at: string;
  expires_at: string | null;
  last_used_at: string | null;
}

/**
 * Serializer for creating a new API Key for the authenticated user.
 * Returns the raw unhashed API Key string ONCE upon successful creation.
 */
export interface APIKeyCreate {
  id: string;
  name?: string;
  key_prefix: string;
  api_key: string;
  is_active: boolean;
  expires_at?: string | null;
  created_at: string;
}

/**
 * Serializer for creating a new API Key for the authenticated user.
 * Returns the raw unhashed API Key string ONCE upon successful creation.
 */
export interface APIKeyCreateRequest {
  name?: string;
  expires_at?: string | null;
}

/**
 * Read-only serializer for access log entries.
 * Exposes all request metadata including HTTP method, path, status code,
 * category, action label, IP address, user agent, and response time.
 */
export interface AccessLog {
  id: string;
  workspace_name: string;
  user: string | null;
  user_email: string;
  user_name: string;
  created_by: string;
  client_code: string;
  category: AccessLogCategoryEnum;
  category_display: string;
  /** Human-readable action label, e.g. 'User Login', 'Uploaded Asset'. */
  action: string;
  /** Optional detailed description of the activity. */
  description: string;
  http_method: string;
  path: string;
  query_string: string;
  status_code: number | null;
  ip_address: string | null;
  user_agent: string;
  /** Type of resource, e.g. 'MediaAsset', 'Contact', 'Template'. */
  resource_type: string;
  /** Primary key of the resource acted upon. */
  resource_id: string;
  /** Response time in milliseconds. */
  response_time_ms: number | null;
  /** Additional structured context about the activity. */
  metadata: unknown;
  created_at: string;
}

export type AccessLogCategoryEnum = "AUTH" | "CREATE" | "READ" | "UPDATE" | "DELETE" | "UPLOAD" | "DOWNLOAD" | "EXPORT" | "API_CALL" | "SYSTEM";

/**
 * Compact serializer for access log list views.
 * Provides fields specifically optimized for the frontend table view.
 */
export interface AccessLogSummary {
  id: string;
  workspace_name: string;
  ip_address: string;
  client_code: string;
  action: string;
  created_by: string;
  created_at: string;
  category: string;
  category_display: string;
  http_method: string;
  path: string;
  status_code: number;
  response_time_ms: number;
}

export interface AssetFolder {
  id: string;
  name: string;
  slug: string;
  file_count: number;
  created_at: string;
  updated_at: string;
}

export interface AssetFolderRequest {
  name: string;
}

export type AssetTypeEnum = "image" | "gif";

/** Serializer for the existing AuditEvent model. */
export interface AuditEvent {
  id: string;
  user: string | null;
  user_email: string;
  action: string;
  resource_type: string;
  resource_id: string | null;
  changes: unknown;
  ip_address: string | null;
  created_at: string;
}

export type AuthenticationTypeEnum = "BASIC" | "NONE" | "OAUTH2";

export interface BulkContactUploadRequest {
  /** CSV or Excel (.xlsx) file containing contact records */
  file: Binary;
}

/** Shared mixin for optional email attachment upload & 35 MB validation. */
export interface BulkSendEmailRequest {
  /** Optional single email attachment (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of email attachments (max 35 MB combined). */
  attachments?: Binary[];
  template_id: string;
  contact_ids: string[];
  fallback_variables?: Record<string, unknown>;
  sender_name?: string;
  sender_email: string;
  provider_id?: string | null;
}

export interface BulkSendWhatsAppRequest {
  contact_ids: string[];
  integration_id?: string | null;
  message_type?: MessageTypeD88Enum;
  message?: string;
  template_id?: string | null;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  async_dispatch?: boolean;
}

/**
 * Create or update a Campaign. Supports selecting an existing template (`template_id`)
 * or creating a new HTML template inline (`new_template`) in the Create Campaign flow.
 */
export interface CampaignCreateUpdate {
  name: string;
  description?: string;
  status?: Status797Enum;
  template_id?: string | null;
  new_template?: InlineCampaignTemplate | null;
  contact_group_id?: string | null;
  contact_ids?: string[];
  subject?: string;
  sender_email?: string;
  sender_name?: string;
  variables?: Record<string, unknown> | null;
}

/**
 * Create or update a Campaign. Supports selecting an existing template (`template_id`)
 * or creating a new HTML template inline (`new_template`) in the Create Campaign flow.
 */
export interface CampaignCreateUpdateRequest {
  name: string;
  description?: string;
  status?: Status797Enum;
  template_id?: string | null;
  new_template?: InlineCampaignTemplateRequest | null;
  contact_group_id?: string | null;
  contact_ids?: string[];
  subject?: string;
  sender_email?: string;
  sender_name?: string;
  variables?: Record<string, unknown> | null;
}

export interface CampaignCustomGroupResponse {
  campaign_id: string;
  campaign_name: string;
  template_id: string | null;
  template_name: string | null;
  file_name: string;
  custom_group_file_name: string;
  updated_at: string | null;
  is_campaign_only: boolean;
  added_to_main_contacts: boolean;
  headers: string[];
  rows: CampaignCustomGroupRow[];
  variables: Record<string, unknown>[];
  export_columns: string[];
  recipients_count: number;
  records: Record<string, unknown>[];
  export_template_url: string;
  uploaded_count?: number;
  errors?: Record<string, unknown>[];
  message?: string;
}

export interface CampaignCustomGroupRow {
  id: string;
  email: string;
  variables: Record<string, unknown>;
}

/** Multipart CSV or Excel (.xlsx) upload payload for Custom Parameterised Contact Group. */
export interface CampaignCustomGroupUploadRequest {
  /** CSV or Excel (.xlsx) file containing 'email' and template variable columns. */
  file: Binary;
  /** Replace existing custom parameterised recipients for this campaign (default: true). */
  replace?: boolean;
  /** Optional comma-separated custom variable names required in addition to linked template and saved campaign variables. */
  variables?: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface CampaignLaunchRequest {
  /** Optional single email attachment (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of email attachments (max 35 MB combined). */
  attachments?: Binary[];
  subject?: string;
  sender_email?: string;
  sender_name?: string;
  provider_id?: string | null;
  variables?: Record<string, unknown>;
  scheduled_at?: string | null;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

/** Shared validation for tenant-scoped template, contact_group, and contact_ids. */
export interface CampaignLinkContactsRequest {
  contact_group_id?: string | null;
  contact_ids?: string[];
}

/** Shared validation for tenant-scoped template, contact_group, and contact_ids. */
export interface CampaignLinkTemplateRequest {
  template_id?: string | null;
  new_template?: InlineCampaignTemplateRequest | null;
}

/**
 * Serializer for Campaign table rows & basic representation:
 * Campaign name | Status | Template linked | Email Group linked | Last edited | Sent emails
 */
export interface CampaignList {
  id: string;
  name: string;
  description: string;
  status: CampaignStatusEnum;
  template_id: string | null;
  template_name: string | null;
  contact_group_id: string | null;
  contact_group_name: string | null;
  custom_group_file_name: string;
  custom_group_contacts_count: number;
  linked_contacts_count: number;
  sent_emails_count: number;
  subject: string;
  sender_email: string;
  sender_name: string;
  variables: unknown;
  scheduled_at: string | null;
  cron_expression: string;
  recurrence: string;
  timezone: string;
  last_sent_at: string | null;
  last_edited: string;
  created_at: string;
  updated_at: string;
}

export interface CampaignPreviewRequestRequest {
  subject?: string;
  variables?: Record<string, unknown>;
  contact_id?: string | null;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface CampaignRescheduleRequest {
  scheduled_at: string;
  cron_expression?: string | null;
  recurrence?: string | null;
  timezone?: string | null;
}

export type CampaignStatusEnum = "DRAFT" | "ACTIVE" | "INACTIVE" | "EXPIRED" | "SCHEDULED" | "PROCESSING" | "COMPLETED" | "CANCELLED";

export interface CampaignStatusRequest {
  status: Status797Enum;
}

export interface CampaignSummaryRow {
  id: string;
  campaign_id: string;
  campaign_name: string;
  name: string;
  status: string;
  mapped_contacts_count: number;
  emails_sent_count: number;
  last_email_sent_on: string | null;
  updated_at: string;
  view_campaign_url: string;
}

export type CardTypeEnum = "accepted-by-meta" | "sent" | "delivered" | "read";

/** Serializer for changing current password for authenticated users. */
export interface ChangePasswordRequest {
  old_password: string;
  new_password: string;
  confirm_password: string;
}

export interface ChangePasswordResponse {
  detail: string;
  message: string;
}

export type ChannelEnum = "email" | "whatsapp";

export interface Contact {
  id: string;
  user_id?: string | null;
  /** User ID (e.g. USR001) */
  contact_id_str?: string | null;
  username?: string;
  email: string;
  first_name?: string;
  last_name?: string;
  country_code?: string;
  phone_number?: string;
  mobile_number: string;
  timezone?: string;
  status?: ContactStatusEnum;
  /** Whether this contact has opted in to receive WhatsApp messages. */
  whatsapp_opt_in?: boolean;
  /** Timestamp when this contact opted out of WhatsApp messages. */
  whatsapp_opted_out_at: string | null;
  metadata?: unknown;
  created_at: string;
  updated_at: string;
}

export interface ContactActivity {
  id: string;
  title: string;
  subject: string;
  status: string;
  timestamp: string;
}

export interface ContactGroup {
  id: string;
  name: string;
  description?: string;
  contacts?: string[];
  created_at: string;
  updated_at: string;
}

export interface ContactGroupRequest {
  name: string;
  description?: string;
  contacts?: string[];
}

export interface ContactRequest {
  user_id?: string | null;
  /** User ID (e.g. USR001) */
  contact_id_str?: string | null;
  username?: string;
  email: string;
  first_name?: string;
  last_name?: string;
  country_code?: string;
  phone_number?: string;
  timezone?: string;
  status?: ContactStatusEnum;
  /** Whether this contact has opted in to receive WhatsApp messages. */
  whatsapp_opt_in?: boolean;
  metadata?: unknown;
}

export type ContactStatusEnum = "SUBSCRIBED" | "UNSUBSCRIBED" | "BOUNCED";

export interface ContactSummary {
  id: string;
  user_id: string;
  /** User ID (e.g. USR001) */
  contact_id_str?: string | null;
  username?: string;
  email: string;
  first_name?: string;
  last_name?: string;
  /** Country calling code (e.g., +91, +1) */
  country_code?: string;
  /** Mobile / Phone number without country code */
  phone_number?: string;
  mobile_number: string;
  timezone?: string;
  status?: ContactStatusEnum;
  created_at: string;
}

export interface ConversationAssignRequest {
  user_id?: string | null;
}

export type ConversationReplyMessageTypeEnum = "text" | "template";

export interface ConversationReplyRequest {
  message_type?: ConversationReplyMessageTypeEnum;
  message?: string;
  template_id?: string | null;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface CreateScheduledEmailRequest {
  /** Optional single email attachment (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of email attachments (max 35 MB combined). */
  attachments?: Binary[];
  recipient_email: string;
  recipient_name?: string;
  sender_name?: string;
  sender_email?: string;
  subject?: string;
  html_content?: string;
  text_content?: string;
  template_id?: string | null;
  provider_id?: string | null;
  variables?: Record<string, unknown>;
  scheduled_at: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  idempotency_key?: string;
}

export interface DashboardAnalytics {
  total_contacts: number;
  new_contacts: number;
  email_overview: EmailOverview;
  status_breakdown?: StatusBreakdown;
  engagement_trends?: Record<string, unknown>;
  schedule_summary?: ScheduleSummaryRow[];
  campaign_summary?: CampaignSummaryRow[];
  recently_added_contacts: ContactSummary[];
  recently_failed_messages: RecentFailedMessage[];
}

export type DatabaseEnum = "healthy" | "unhealthy";

export interface DeliveryEvent {
  id: string;
  email_message: string;
  event_type: EventType4c6Enum;
  provider_event_id: string | null;
  raw_payload: unknown;
  created_at: string;
}

export interface DeliveryEventIngestRequest {
  email_message_id?: string | null;
  message_code?: string;
  vendor_message_id?: string;
  recipient_email?: string;
  event_type: EventType4c6Enum;
  provider_event_id?: string;
  reason?: string;
  is_permanent_bounce?: boolean;
  raw_payload?: Record<string, unknown>;
}

export type DirectionEnum = "OUTBOUND" | "INBOUND";

export interface EmailLog {
  id: string;
  message_id: string;
  sender_name: string;
  sender_email: string;
  receiver_name: string;
  receiver_email: string;
  template_name: string;
  subject: string;
  note: string;
  failure_reason: string;
  status: EmailMessageStatusEnum;
  attachments: Record<string, unknown>[];
  created_at: string;
}

export type EmailMessageStatusEnum = "PENDING" | "QUEUED" | "PROCESSING" | "SENT" | "DELIVERED" | "FAILED";

export interface EmailOverview {
  total_email: number;
  total_attempted?: number;
  sent: number;
  delivered: number;
  sent_unconfirmed?: number;
  opened: number;
  clicked: number;
  unique_opened?: number;
  unique_clicked?: number;
  bounced: number;
  complaint: number;
  failed: number;
  pending?: number;
}

export interface EmailPreview {
  id: string;
  message_id: string;
  sender_name: string;
  sender_email: string;
  receiver_name: string;
  receiver_email: string;
  template_name: string;
  subject: string;
  note: string;
  failure_reason: string;
  status: EmailMessageStatusEnum;
  attachments: Record<string, unknown>[];
  created_at: string;
  html_content?: string;
  text_content?: string;
  metadata?: unknown;
}

export type EventType4c6Enum = "PROCESSED" | "DROPPED" | "DELIVERED" | "BOUNCED" | "COMPLAINT" | "OPENED" | "CLICKED" | "UNSUBSCRIBED";

/** Serializer for requesting a password reset email instructions. */
export interface ForgotPasswordRequest {
  email: string;
}

export interface ForgotPasswordResponse {
  detail: string;
  message: string;
}

/** Shared mixin for optional email attachment upload & 35 MB validation. */
export interface GroupSendEmailRequest {
  /** Optional single email attachment (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of email attachments (max 35 MB combined). */
  attachments?: Binary[];
  template_id: string;
  group_id: string;
  fallback_variables?: Record<string, unknown>;
  sender_name?: string;
  sender_email: string;
  provider_id?: string | null;
}

export interface GroupSendWhatsAppRequest {
  contact_group_id: string;
  integration_id?: string | null;
  message_type?: MessageTypeD88Enum;
  message?: string;
  template_id?: string | null;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  async_dispatch?: boolean;
}

export type HeaderTypeEnum = "NONE" | "TEXT" | "IMAGE" | "VIDEO" | "DOCUMENT";

export interface HealthCheckResponse {
  /**
   * Overall system health status ('ok' or 'degraded').
   * * `ok` - ok
   * * `degraded` - degraded
   */
  status: HealthCheckResponseStatusEnum;
  /**
   * Database connectivity status ('healthy' or 'unhealthy').
   * * `healthy` - healthy
   * * `unhealthy` - unhealthy
   */
  database: DatabaseEnum;
}

export type HealthCheckResponseStatusEnum = "ok" | "degraded";

/** Inline HTML template creation payload during Campaign creation or template linking. */
export interface InlineCampaignTemplate {
  /** Optional starter layout key from GET /api/v1/templates/layouts/. */
  layout_key?: string;
  name: string;
  subject?: string;
  description?: string;
  html_content?: string;
  text_content?: string;
  action_types?: string[];
  design_config?: Record<string, unknown>;
  placeholders?: TemplatePlaceholder[];
}

/** Inline HTML template creation payload during Campaign creation or template linking. */
export interface InlineCampaignTemplateRequest {
  /** Optional starter layout key from GET /api/v1/templates/layouts/. */
  layout_key?: string;
  name: string;
  subject?: string;
  description?: string;
  html_content?: string;
  text_content?: string;
  action_types?: string[];
  design_config?: Record<string, unknown>;
  placeholders?: TemplatePlaceholderRequest[];
}

export interface InvitationCreate {
  role?: RoleEnum;
}

export interface InvitationCreateRequest {
  email: string;
  role?: RoleEnum;
}

export type ItemTypeEnum = "campaign" | "message";

export interface Login {
  access: string;
  refresh: string;
  user: User;
  tenants: TenantMembershipSummary[];
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface Logout {
  refresh: string;
  message?: string;
}

export interface LogoutRequest {
  refresh: string;
}

export interface MediaAsset {
  id: string;
  folder?: string | null;
  folder_name: string;
  name: string;
  file: string;
  /** File size in bytes */
  file_size: number;
  formatted_file_size: string;
  mime_type: string;
  public_url: string;
  template_url: string;
  created_at: string;
  updated_at: string;
}

export interface MediaAssetRequest {
  folder?: string | null;
  name: string;
  file: Binary;
}

export interface MediaAssetUploadRequest {
  folder?: string | null;
  /** File asset to upload (PNG, JPG, GIF, WebP, SVG up to 10MB) */
  file: Binary;
  /**
   * Optional filter: set to 'gif' to restrict upload strictly to GIF files.
   * * `image` - Image
   * * `gif` - GIF
   */
  asset_type?: AssetTypeEnum;
}

export interface Membership {
  id: string;
  user_id: string;
  user_email: string;
  user_first_name: string;
  user_last_name: string;
  role?: RoleEnum;
  status?: MembershipStatusEnum;
  created_at: string;
  updated_at: string;
}

export interface MembershipCreate {
  role?: RoleEnum;
  status?: MembershipStatusEnum;
}

export interface MembershipCreateRequest {
  email: string;
  role?: RoleEnum;
  status?: MembershipStatusEnum;
}

export type MembershipStatusEnum = "ACTIVE" | "INACTIVE";

export interface MembershipUpdate {
  role?: RoleEnum;
  status?: MembershipStatusEnum;
}

export interface MembershipUpdateRequest {
  role?: RoleEnum;
  status?: MembershipStatusEnum;
}

export type MessageTypeD88Enum = "text" | "template" | "image" | "document" | "video";

export interface PatchedAssetFolderRequest {
  name?: string;
}

/**
 * Create or update a Campaign. Supports selecting an existing template (`template_id`)
 * or creating a new HTML template inline (`new_template`) in the Create Campaign flow.
 */
export interface PatchedCampaignCreateUpdateRequest {
  name?: string;
  description?: string;
  status?: Status797Enum;
  template_id?: string | null;
  new_template?: InlineCampaignTemplateRequest | null;
  contact_group_id?: string | null;
  contact_ids?: string[];
  subject?: string;
  sender_email?: string;
  sender_name?: string;
  variables?: Record<string, unknown> | null;
}

/** Shared validation for tenant-scoped template, contact_group, and contact_ids. */
export interface PatchedCampaignLinkContactsRequest {
  contact_group_id?: string | null;
  contact_ids?: string[];
}

export interface PatchedCampaignStatusRequest {
  status?: Status797Enum;
}

export interface PatchedContactGroupRequest {
  name?: string;
  description?: string;
  contacts?: string[];
}

export interface PatchedContactRequest {
  user_id?: string | null;
  /** User ID (e.g. USR001) */
  contact_id_str?: string | null;
  username?: string;
  email?: string;
  first_name?: string;
  last_name?: string;
  country_code?: string;
  phone_number?: string;
  timezone?: string;
  status?: ContactStatusEnum;
  /** Whether this contact has opted in to receive WhatsApp messages. */
  whatsapp_opt_in?: boolean;
  metadata?: unknown;
}

export interface PatchedMediaAssetRequest {
  folder?: string | null;
  name?: string;
  file?: Binary;
}

export interface PatchedMembershipUpdateRequest {
  role?: RoleEnum;
  status?: MembershipStatusEnum;
}

export interface PatchedProviderConfigurationCreateUpdateRequest {
  name?: string;
  provider_type?: ProviderTypeEnum;
  senders?: SenderRequest[];
  smtp_host?: string;
  smtp_port?: number;
  tls_enabled?: boolean;
  authentication_type?: AuthenticationTypeEnum;
  smtp_user?: string;
  smtp_password?: string;
  /** AWS Region e.g. US East (N. Virginia) - us-east-1 */
  aws_region?: string;
  /** AWS Access Key ID */
  aws_access_key_id?: string;
  aws_secret_access_key?: string;
  /** Rate limit for marketing emails per minute */
  rate_limit_per_minute?: number;
  is_active?: boolean;
  /** Priority routing order (lower is higher priority) */
  priority?: number;
  /** Encrypted API keys and secrets */
  encrypted_credentials?: unknown;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface PatchedScheduledWhatsAppMessageRequest {
  integration_id?: string | null;
  contact_id?: string;
  template?: string | null;
  template_id?: string | null;
  message_type?: MessageTypeD88Enum;
  body?: string;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  media_url?: string;
  scheduled_at?: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

export interface PatchedTemplateRequest {
  name?: string;
  subject?: string;
  description?: string;
  status?: TemplateStatusEnum;
  /** Action categories e.g. Onboarding */
  action_types?: unknown;
  /** Color and design settings for the template */
  design_config?: unknown;
  html_content?: string;
  text_content?: string;
  placeholders?: TemplatePlaceholderRequest[];
  /** Optional single default attachment for emails using this template (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of default attachments for this template (max 35 MB combined). */
  attachment_files?: Binary[];
  /** Set true on update to remove existing template attachments before saving any new ones. */
  clear_attachments?: boolean;
}

export interface PatchedTenantUpdateRequest {
  name?: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
}

export interface PatchedTransactionalNotificationRequest {
  name?: string;
  /** Unique API identifier key (e.g. welcome_email) */
  api_identifier?: string;
  template_id?: string | null;
  /** Description of when this notification is triggered */
  description?: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface PatchedUpdateScheduledEmailRequest {
  /** Timestamp in UTC when this email should be dispatched */
  scheduled_at?: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  recipient_name?: string;
  recipient_email?: string;
  sender_name?: string;
  sender_email?: string;
  subject?: string;
  html_content?: string;
  text_content?: string;
  /** Variables passed to template placeholders upon delivery */
  variables?: unknown;
  provider_id?: string | null;
}

export interface PatchedWebhookEndpointCreateUpdateRequest {
  name?: string;
  url?: string;
  events?: string[];
  is_active?: boolean;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface PatchedWhatsAppCampaignRequest {
  name?: string;
  description?: string;
  integration?: string | null;
  template?: string | null;
  contact_group?: string | null;
  contacts?: string[];
  message_type?: MessageTypeD88Enum;
  body_text?: string;
  variables?: unknown;
  scheduled_at?: string | null;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

export interface PatchedWhatsAppCannedReplyRequest {
  title?: string;
  shortcut?: string;
  body?: string;
  category?: string;
}

export interface PatchedWhatsAppIntegrationCreateUpdateRequest {
  /** Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). */
  name?: string;
  /** Meta WhatsApp Business Phone Number ID from App Dashboard > WhatsApp > API Setup. */
  phone_number_id?: string;
  /** Optional Meta WhatsApp Business Account (WABA) ID. */
  waba_id?: string;
  /** Display phone number (e.g. '+15551234567'). */
  display_phone_number?: string;
  /** Meta Graph API System User / temporary access token. */
  access_token?: string;
  /** Meta App Secret for X-Hub-Signature-256 webhook verification. */
  app_secret?: string;
  /** Verify token for Meta GET webhook challenge verification. */
  webhook_verify_token?: string;
  /** Meta Graph API version (e.g. 'v23.0'). */
  api_version?: string;
  transport_mode?: TransportModeEnum;
  is_active?: boolean;
  is_default?: boolean;
}

export interface PatchedWhatsAppTemplateRequest {
  integration?: string | null;
  /** Meta template name (lowercase alphanumeric and underscores, e.g. 'order_update'). */
  name?: string;
  category?: WhatsAppTemplateCategoryEnum;
  language_code?: string;
  header_type?: HeaderTypeEnum;
  header_text?: string;
  media_asset?: string | null;
  header_media_url?: string;
  /** Template body using Meta positional placeholders such as {{1}}, {{2}}. */
  body_text?: string;
  footer_text?: string;
  buttons?: unknown;
  sample_variables?: unknown;
  is_active?: boolean;
}

export interface ProviderConfiguration {
  id: string;
  name: string;
  provider_type?: ProviderTypeEnum;
  senders?: Sender[];
  smtp_host?: string;
  smtp_port?: number;
  tls_enabled?: boolean;
  authentication_type?: AuthenticationTypeEnum;
  smtp_user?: string;
  has_password: boolean;
  /** AWS Region e.g. US East (N. Virginia) - us-east-1 */
  aws_region?: string;
  /** AWS Access Key ID */
  aws_access_key_id?: string;
  has_secret_key: boolean;
  /** Rate limit for marketing emails per minute */
  rate_limit_per_minute?: number;
  is_active?: boolean;
  /** Priority routing order (lower is higher priority) */
  priority?: number;
  created_at: string;
  updated_at: string;
}

export interface ProviderConfigurationCreateUpdate {
  id: string;
  name: string;
  provider_type?: ProviderTypeEnum;
  senders?: Sender[];
  smtp_host?: string;
  smtp_port?: number;
  tls_enabled?: boolean;
  authentication_type?: AuthenticationTypeEnum;
  smtp_user?: string;
  /** AWS Region e.g. US East (N. Virginia) - us-east-1 */
  aws_region?: string;
  /** AWS Access Key ID */
  aws_access_key_id?: string;
  /** Rate limit for marketing emails per minute */
  rate_limit_per_minute?: number;
  is_active?: boolean;
  /** Priority routing order (lower is higher priority) */
  priority?: number;
  /** Encrypted API keys and secrets */
  encrypted_credentials?: unknown;
}

export interface ProviderConfigurationCreateUpdateRequest {
  name: string;
  provider_type?: ProviderTypeEnum;
  senders?: SenderRequest[];
  smtp_host?: string;
  smtp_port?: number;
  tls_enabled?: boolean;
  authentication_type?: AuthenticationTypeEnum;
  smtp_user?: string;
  smtp_password?: string;
  /** AWS Region e.g. US East (N. Virginia) - us-east-1 */
  aws_region?: string;
  /** AWS Access Key ID */
  aws_access_key_id?: string;
  aws_secret_access_key?: string;
  /** Rate limit for marketing emails per minute */
  rate_limit_per_minute?: number;
  is_active?: boolean;
  /** Priority routing order (lower is higher priority) */
  priority?: number;
  /** Encrypted API keys and secrets */
  encrypted_credentials?: unknown;
}

export interface ProviderType {
  key: string;
  label: string;
  description: string;
}

export type ProviderTypeEnum = "SMTP" | "AWS_SES" | "SENDGRID" | "MAILGUN" | "POSTMARK" | "MOCK";

export interface RecentFailedMessage {
  id: string;
  recipient_email: string;
  subject: string;
  status?: EmailMessageStatusEnum;
  /** User-friendly reason for dispatch or delivery failure when status is FAILED */
  failure_reason?: string;
  metadata?: unknown;
  created_at: string;
}

/** Serializer for confirming password reset via single-use reset token. */
export interface ResetPasswordRequest {
  uid?: string;
  uidb64?: string;
  token: string;
  new_password: string;
  confirm_password?: string;
}

export interface ResetPasswordResponse {
  detail: string;
  message: string;
}

export type RoleEnum = "PLATFORM_ADMIN" | "TENANT_ADMIN" | "TEMPLATE_MANAGER" | "CAMPAIGN_MANAGER" | "SENDER" | "VIEWER" | "EDITOR" | "OWNER";

export interface ScheduleSummaryRow {
  id: string;
  campaign_id: string;
  campaign_name: string;
  contact_group_id: string | null;
  contact_group_name: string | null;
  contacts_count: number;
  scheduled_at: string | null;
  status: string;
  view_schedule_url: string;
}

export interface ScheduledEmail {
  id: string;
  recipient_name?: string;
  recipient_email: string;
  sender_name?: string;
  sender_email?: string;
  subject: string;
  html_content?: string;
  text_content?: string;
  /** Optional template reference for dynamic generation */
  template?: string | null;
  template_name: string | null;
  template_version?: string | null;
  provider: string;
  provider_name: string | null;
  provider_type: string | null;
  /** Variables passed to template placeholders upon delivery */
  variables?: unknown;
  /** Timestamp in UTC when this email should be dispatched */
  scheduled_at: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  status: Status636Enum;
  created_by: string | null;
  created_by_email: string | null;
  sent_at: string | null;
  failure_reason: string;
  /** Associated dispatched EmailMessage audit log */
  email_message: string | null;
  email_message_code: string | null;
  idempotency_key?: string | null;
  attachments: Record<string, unknown>[];
  created_at: string;
  updated_at: string;
  metadata?: unknown;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface ScheduledWhatsAppMessage {
  id: string;
  integration: string | null;
  contact: string;
  template?: string | null;
  recipient_phone: string;
  message_type?: MessageTypeD88Enum;
  body?: string;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  media_url?: string;
  scheduled_at: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  status: Status636Enum;
  message_log: string | null;
  failure_reason: string;
  created_at: string;
  updated_at: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface ScheduledWhatsAppMessageRequest {
  integration_id?: string | null;
  contact_id: string;
  template?: string | null;
  template_id?: string | null;
  message_type?: MessageTypeD88Enum;
  body?: string;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  media_url?: string;
  scheduled_at: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

/** Shared mixin for optional email attachment upload & 35 MB validation. */
export interface SendEmailRequest {
  /** Optional single email attachment (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of email attachments (max 35 MB combined). */
  attachments?: Binary[];
  recipient_email: string;
  recipient_name?: string;
  sender_name?: string;
  sender_email?: string;
  subject: string;
  html_content?: string;
  text_content?: string;
  template_id?: string | null;
  template_name?: string;
  provider_id?: string | null;
  note?: string;
}

export interface SendTestEmailRequest {
  provider_id?: string;
  sender_email?: string;
  from_name?: string;
  recipient_email: string;
  cc_emails?: string;
  bcc_emails?: string;
  reply_to?: string;
  attachment?: Binary | null;
}

export interface SendWhatsAppMessageRequest {
  /** UUID or phone_number of an existing Contact in the shared contacts database. */
  contact_id: string;
  integration_id?: string | null;
  message_type?: MessageTypeD88Enum;
  message?: string;
  template_id?: string | null;
  template_name?: string;
  language_code?: string;
  variables?: unknown;
  media_asset_id?: string | null;
  media_url?: string;
  async_dispatch?: boolean;
}

export interface Sender {
  name?: string;
  email: string;
  is_default?: boolean;
}

export interface SenderRequest {
  name?: string;
  email: string;
  is_default?: boolean;
}

export type Status636Enum = "SCHEDULED" | "PROCESSING" | "SENT" | "FAILED" | "CANCELLED";

export type Status797Enum = "DRAFT" | "ACTIVE" | "INACTIVE" | "EXPIRED" | "CANCELLED";

export interface StatusBreakdown {
  delivered: number;
  sent_unconfirmed: number;
  bounced: number;
  other_failed: number;
  processing: number;
}

export interface Template {
  id: string;
  name: string;
  slug: string;
  subject?: string;
  description?: string;
  status?: TemplateStatusEnum;
  /** Action categories e.g. Onboarding */
  action_types?: unknown;
  /** Color and design settings for the template */
  design_config?: unknown;
  html_content?: string;
  text_content?: string;
  placeholders?: TemplatePlaceholder[];
  attachments: Record<string, unknown>[];
  created_at: string;
  updated_at: string;
}

export interface TemplatePlaceholder {
  id: number;
  name: string;
  default_value?: string;
  is_required?: boolean;
}

export interface TemplatePlaceholderRequest {
  name: string;
  default_value?: string;
  is_required?: boolean;
}

export interface TemplateRender {
  /** Variable key-values to render template */
  variables?: Record<string, unknown>;
}

export interface TemplateRenderRequest {
  /** Variable key-values to render template */
  variables?: Record<string, unknown>;
}

/** Rendered subject and HTML of a template. */
export interface TemplateRenderResult {
  subject?: string;
  html_content?: string;
}

export interface TemplateRequest {
  name: string;
  subject?: string;
  description?: string;
  status?: TemplateStatusEnum;
  /** Action categories e.g. Onboarding */
  action_types?: unknown;
  /** Color and design settings for the template */
  design_config?: unknown;
  html_content?: string;
  text_content?: string;
  placeholders?: TemplatePlaceholderRequest[];
  /** Optional single default attachment for emails using this template (max 35 MB). */
  attachment?: Binary | null;
  /** Optional list of default attachments for this template (max 35 MB combined). */
  attachment_files?: Binary[];
  /** Set true on update to remove existing template attachments before saving any new ones. */
  clear_attachments?: boolean;
}

export type TemplateStatusEnum = "ACTIVE" | "DRAFT" | "ARCHIVED";

export interface Tenant {
  id: string;
  name: string;
  slug: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
  is_active: boolean;
  created_at: string;
  updated_at: string;
}

export interface TenantCreate {
  id: string;
  name: string;
  slug: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
}

export interface TenantCreateRequest {
  name: string;
  slug: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
}

export interface TenantMembershipSummary {
  id: string;
  name: string;
  slug: string;
  website: string;
  logo_url: string;
  role: string;
}

export type TenantStatusEnum = "ACTIVE" | "INACTIVE" | "SUSPENDED";

export interface TenantUpdate {
  name: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
}

export interface TenantUpdateRequest {
  name: string;
  /** Workspace domain / website URL */
  website?: string;
  /** Workspace logo / favicon URL */
  logo_url?: string;
  status?: TenantStatusEnum;
}

export interface TestEmailProviderRequest {
  /** Mandatory recipient email address to receive the test email. */
  recipient_email: string;
}

export type TestWebhookEventTypeEnum = "contact.created" | "contact.deleted" | "contact.updated" | "list.subscribed" | "list.unsubscribed" | "list.confirmed" | "list.resubscribed" | "list.bounced" | "list.complained" | "list.pending" | "list.removed" | "segment.joined" | "segment.left" | "email.sent" | "email.delivered" | "email.opened" | "email.clicked" | "email.bounced" | "email.complained" | "email.unsubscribed" | "whatsapp.sent" | "whatsapp.delivered" | "whatsapp.read" | "whatsapp.failed" | "whatsapp.received" | "whatsapp.template_status_updated" | "custom_event.created" | "custom_event.updated" | "custom_event.deleted";

export interface TestWebhookRequest {
  event_type?: TestWebhookEventTypeEnum;
}

export interface TestWhatsAppContactRequest {
  /** UUID or phone_number of an existing Contact in the tenant's contacts database. */
  contact_id: string;
  /**
   * Use 'text' (within 24h window) or 'template' (e.g. 'hello_world').
   * * `text` - Text
   * * `template` - Template
   * * `image` - Image
   * * `document` - Document
   * * `video` - Video
   */
  message_type?: MessageTypeD88Enum;
  /** Text body when message_type='text'. */
  message?: string;
  preview_url?: boolean;
  /** Approved Meta template name when message_type='template'. */
  template_name?: string;
  /** Template language code (e.g. 'en_US'). */
  language_code?: string;
  variables?: unknown;
}

export interface TokenRefresh {
  access: string;
  refresh: string;
}

export interface TokenRefreshRequest {
  refresh: string;
}

export type ToneEnum = "professional" | "friendly" | "formal" | "casual" | "urgent" | "persuasive" | "informative";

export interface TransactionalNotification {
  id: string;
  /** Human-readable ID (e.g. ID001) */
  display_id: string;
  name: string;
  /** Unique API identifier key (e.g. welcome_email) */
  api_identifier: string;
  template_id?: string | null;
  template_name: string;
  /** Description of when this notification is triggered */
  description?: string;
  created_at: string;
  updated_at: string;
}

export interface TransactionalNotificationRequest {
  name: string;
  /** Unique API identifier key (e.g. welcome_email) */
  api_identifier: string;
  template_id?: string | null;
  /** Description of when this notification is triggered */
  description?: string;
}

export type TransportModeEnum = "CLOUD_API" | "SANDBOX";

export interface UnifiedScheduledItem {
  id: string;
  channel: ChannelEnum;
  item_type: ItemTypeEnum;
  title: string;
  campaign_id: string | null;
  campaign_name: string | null;
  recipient: string;
  contact_group_name: string | null;
  contacts_count: number;
  status: string;
  scheduled_at: string | null;
  cron_expression: string;
  recurrence: string;
  timezone: string;
  created_at: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface UpdateScheduledEmail {
  /** Timestamp in UTC when this email should be dispatched */
  scheduled_at?: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  recipient_name?: string;
  recipient_email?: string;
  sender_name?: string;
  sender_email?: string;
  subject?: string;
  html_content?: string;
  text_content?: string;
  /** Variables passed to template placeholders upon delivery */
  variables?: unknown;
  provider_id?: string | null;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface UpdateScheduledEmailRequest {
  /** Timestamp in UTC when this email should be dispatched */
  scheduled_at?: string;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  recipient_name?: string;
  recipient_email?: string;
  sender_name?: string;
  sender_email?: string;
  subject?: string;
  html_content?: string;
  text_content?: string;
  /** Variables passed to template placeholders upon delivery */
  variables?: unknown;
  provider_id?: string | null;
}

export interface User {
  id: string;
  email: string;
  /** Required. 150 characters or fewer. Letters, digits and @/./+/-/_ only. */
  username: string;
  first_name?: string;
  last_name?: string;
  /** Designates whether this user should be treated as active. Unselect this instead of deleting accounts. */
  is_active?: boolean;
  /** Designates whether the user can log into this admin site. */
  is_staff: boolean;
  /** Designates that this user has all permissions without explicitly assigning them. */
  is_superuser: boolean;
  must_change_password: boolean;
  created_at: string;
}

export interface UserMe {
  id: string;
  email: string;
  /** Required. 150 characters or fewer. Letters, digits and @/./+/-/_ only. */
  username: string;
  first_name: string;
  last_name: string;
  /** Designates whether this user should be treated as active. Unselect this instead of deleting accounts. */
  is_active: boolean;
  /** Designates whether the user can log into this admin site. */
  is_staff: boolean;
  /** Designates that this user has all permissions without explicitly assigning them. */
  is_superuser: boolean;
  must_change_password: boolean;
  created_at: string;
  tenants: Record<string, unknown>[];
  current_tenant: Record<string, unknown> | null;
  current_role: string | null;
}

export interface UserRegister {
  access: string;
  refresh: string;
  user: User;
  tenants: TenantMembershipSummary[];
}

export interface UserRegisterRequest {
  email: string;
  password: string;
  first_name?: string;
  last_name?: string;
  username?: string;
  organization_name?: string;
}

export interface UserRequest {
  email: string;
  /** Required. 150 characters or fewer. Letters, digits and @/./+/-/_ only. */
  username: string;
  first_name?: string;
  last_name?: string;
  /** Designates whether this user should be treated as active. Unselect this instead of deleting accounts. */
  is_active?: boolean;
}

/** Serializer for checking validity of a password reset token before form submission. */
export interface ValidateResetTokenRequest {
  uid?: string;
  uidb64?: string;
  token: string;
}

export interface ValidateResetTokenResponse {
  valid: boolean;
  detail: string;
}

export interface WebhookEndpoint {
  id: string;
  name: string;
  url: string;
  /** Secret key used for HMAC payload signature verification */
  secret: string;
  secret_masked: string;
  /** List of subscribed event keys e.g. ['contact.created', 'email.delivered'] */
  events?: unknown;
  is_active?: boolean;
  created_at: string;
  updated_at: string;
}

export interface WebhookEndpointCreateUpdate {
  id: string;
  name: string;
  url: string;
  events?: string[];
  is_active?: boolean;
  /** Signing secret of the webhook endpoint, returned when it is created. */
  secret?: string;
  secret_masked?: string;
  created_at?: string;
  updated_at?: string;
}

export interface WebhookEndpointCreateUpdateRequest {
  name: string;
  url: string;
  events?: string[];
  is_active?: boolean;
}

export interface WebhookEndpointRequest {
  name: string;
  url: string;
  /** List of subscribed event keys e.g. ['contact.created', 'email.delivered'] */
  events?: unknown;
  is_active?: boolean;
}

export interface WebhookEventChoice {
  /** Unique event subscription identifier e.g. 'email.delivered' */
  key: string;
  /** Human-readable event name */
  label: string;
}

export interface WhatsAppAcceptedByMetaKPI {
  accepted_by_meta_pct: number;
  accepted_count: number;
  total_triggered: number;
  failed_count: number;
  pending_count: number;
}

export interface WhatsAppAnalyticsResponse {
  total_contacts: number;
  whatsapp_opted_in_contacts: number;
  total_messages: number;
  sent_count: number;
  delivered_count: number;
  read_count: number;
  failed_count: number;
  accepted_rate: number;
  delivery_rate: number;
  read_rate: number;
  kpi_descriptions: Record<string, unknown>;
  message_overview: WhatsAppMessageOverview;
  status_breakdown: WhatsAppStatusBreakdown;
  trends: WhatsAppTrendPoint[];
  engagement_trends: WhatsAppTrendPoint[];
  trends_totals: Record<string, unknown>;
  campaign_summary: WhatsAppCampaignSummaryRow[];
  schedule_summary: WhatsAppScheduleSummaryRow[];
  recent_failed_messages: Record<string, unknown>[];
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface WhatsAppCampaign {
  id: string;
  name: string;
  description?: string;
  status: WhatsAppCampaignStatusEnum;
  integration?: string | null;
  template?: string | null;
  template_name: string;
  contact_group?: string | null;
  contact_group_name: string;
  group_name: string;
  contacts?: string[];
  contact_count: number;
  mapped_contacts_count: number;
  sent_count: number;
  delivered_count: number;
  read_count: number;
  failed_count: number;
  message_type?: MessageTypeD88Enum;
  body_text?: string;
  variables?: unknown;
  scheduled_at?: string | null;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
  last_sent_at: string | null;
  created_by: string | null;
  created_at: string;
  updated_at: string;
}

export interface WhatsAppCampaignCardDetail {
  campaign_id: string;
  campaign_name: string;
  card_type: string;
  title?: string;
  description?: string;
  total?: number;
  pagination?: Record<string, unknown>;
  sessions?: WhatsAppCampaignSessionSummaryRow[];
  records?: Record<string, unknown>[];
  export_url: string;
  export_csv_url: string;
  export_pdf_url: string;
}

export interface WhatsAppCampaignDashboard {
  id: string;
  name: string;
  description: string;
  status: string;
  message_type: string;
  scheduled_at: string | null;
  cron_expression: string;
  recurrence: string;
  timezone: string;
  last_sent_at: string | null;
  created_at: string;
  updated_at: string;
  integration: Record<string, unknown> | null;
  template: Record<string, unknown> | null;
  contact_group: Record<string, unknown> | null;
  cards: WhatsAppCampaignDashboardCards;
  kpi_endpoints: Record<string, unknown>;
  sessions: WhatsAppCampaignSessionSummaryRow[];
}

export interface WhatsAppCampaignDashboardCards {
  contacts_linked_count: number;
  eligible_contacts_count: number;
  suppressed_contacts_count: number;
  estimated_recipients: number;
  messages_sent_count: number;
  delivered_count: number;
  read_count: number;
  failed_count: number;
  delivery_rate_pct: number;
  read_rate_pct: number;
  last_message_sent_on: string | null;
  status: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface WhatsAppCampaignLaunchRequest {
  scheduled_at?: string | null;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface WhatsAppCampaignRequest {
  name: string;
  description?: string;
  integration?: string | null;
  template?: string | null;
  contact_group?: string | null;
  contacts?: string[];
  message_type?: MessageTypeD88Enum;
  body_text?: string;
  variables?: unknown;
  scheduled_at?: string | null;
  cron_expression?: string;
  recurrence?: string;
  timezone?: string;
}

/** DRF serializer mixin validating cron_expression, recurrence, and timezone. */
export interface WhatsAppCampaignRescheduleRequest {
  scheduled_at: string;
  cron_expression?: string | null;
  recurrence?: string | null;
  timezone?: string | null;
}

export interface WhatsAppCampaignSession {
  id: string;
  campaign: string;
  session_number: number;
  status: WhatsAppCampaignSessionStatusEnum;
  template: string | null;
  contact_group: string | null;
  contact_group_name: string;
  audience_segment: string;
  total_recipients: number;
  sent_count: number;
  delivered_count: number;
  read_count: number;
  failed_count: number;
  scheduled_at: string | null;
  cron_expression: string;
  recurrence: string;
  timezone: string;
  sent_at: string | null;
  created_at: string;
}

export type WhatsAppCampaignSessionStatusEnum = "SCHEDULED" | "PROCESSING" | "SENT" | "PARTIAL" | "FAILED" | "CANCELLED";

export interface WhatsAppCampaignSessionSummaryRow {
  id: string;
  session_id: string;
  session_number: number;
  status: string;
  contact_group_id: string | null;
  contact_group_name: string | null;
  audience_segment: string;
  total_recipients: number;
  sent_count: number;
  delivered_count: number;
  read_count: number;
  failed_count: number;
  scheduled_at: string | null;
  sent_at: string | null;
  created_at: string;
  timestamp: string | null;
  export_url: string;
  export_csv_url: string;
  export_pdf_url: string;
}

export type WhatsAppCampaignStatusEnum = "DRAFT" | "ACTIVE" | "SCHEDULED" | "PROCESSING" | "COMPLETED" | "CANCELLED";

export interface WhatsAppCampaignSummaryRow {
  id: string;
  campaign_id: string;
  name: string;
  campaign_name: string;
  status: string;
  message_type: string;
  mapped_contacts: number;
  mapped_contacts_count: number;
  messages_sent: number;
  messages_sent_count: number;
  last_sent_at: string | null;
  created_at: string;
  view_campaign_url: string;
}

export interface WhatsAppCannedReply {
  id: string;
  title: string;
  shortcut?: string;
  body: string;
  category?: string;
  created_at: string;
  updated_at: string;
}

export interface WhatsAppCannedReplyRequest {
  title: string;
  shortcut?: string;
  body: string;
  category?: string;
}

export interface WhatsAppConversation {
  id: string;
  integration: string | null;
  contact: string | null;
  contact_name: string;
  contact_phone: string;
  status: WhatsAppConversationStatusEnum;
  assigned_to: string | null;
  last_message_at: string | null;
  /** Timestamp of last inbound message; determines 24-hour free-form reply window. */
  last_inbound_at: string | null;
  is_24h_window_open: boolean;
  window_expires_at: string;
  unread_count: number;
  created_at: string;
  updated_at: string;
}

export type WhatsAppConversationStatusEnum = "OPEN" | "RESOLVED" | "ARCHIVED";

export interface WhatsAppDashboardCardDetail {
  card_type: CardTypeEnum;
  title: string;
  description: string;
  range: string;
  total: number;
  pagination: Record<string, unknown>;
  summary: Record<string, unknown>;
  export_csv_url: string;
  export_pdf_url: string;
  records: WhatsAppDashboardCardRecord[];
}

export interface WhatsAppDashboardCardRecord {
  id: string;
  contact_id: string | null;
  recipient: string;
  recipient_phone: string;
  recipient_name: string;
  template_or_code: string;
  template_name: string;
  message_code: string;
  sent_by_number: string;
  status: string;
  meta_message_id: string;
  delivered_at: string | null;
  read_at: string | null;
  timestamp: string;
}

export interface WhatsAppDeliveredKPI {
  delivered_count: number;
  delivery_rate_pct: number;
  sent_count: number;
}

/** Read serializer masking all encrypted Meta credentials. */
export interface WhatsAppIntegration {
  id: string;
  /** Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). */
  name: string;
  /** Meta WhatsApp Business Phone Number ID from App Dashboard > WhatsApp > API Setup. */
  phone_number_id: string;
  /** Optional Meta WhatsApp Business Account (WABA) ID. */
  waba_id?: string;
  /** Display phone number (e.g. '+15551234567'). */
  display_phone_number?: string;
  /** Meta Graph API version (e.g. 'v23.0'). */
  api_version?: string;
  transport_mode?: TransportModeEnum;
  has_access_token: boolean;
  masked_access_token: string;
  has_app_secret: boolean;
  masked_app_secret: string;
  has_webhook_verify_token: boolean;
  is_active?: boolean;
  is_default?: boolean;
  created_at: string;
  updated_at: string;
}

export interface WhatsAppIntegrationCreateUpdate {
  id: string;
  /** Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). */
  name: string;
  /** Meta WhatsApp Business Phone Number ID from App Dashboard > WhatsApp > API Setup. */
  phone_number_id: string;
  /** Optional Meta WhatsApp Business Account (WABA) ID. */
  waba_id?: string;
  /** Display phone number (e.g. '+15551234567'). */
  display_phone_number?: string;
  /** Meta Graph API version (e.g. 'v23.0'). */
  api_version?: string;
  transport_mode?: TransportModeEnum;
  is_active?: boolean;
  is_default?: boolean;
}

export interface WhatsAppIntegrationCreateUpdateRequest {
  /** Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). */
  name: string;
  /** Meta WhatsApp Business Phone Number ID from App Dashboard > WhatsApp > API Setup. */
  phone_number_id: string;
  /** Optional Meta WhatsApp Business Account (WABA) ID. */
  waba_id?: string;
  /** Display phone number (e.g. '+15551234567'). */
  display_phone_number?: string;
  /** Meta Graph API System User / temporary access token. */
  access_token: string;
  /** Meta App Secret for X-Hub-Signature-256 webhook verification. */
  app_secret?: string;
  /** Verify token for Meta GET webhook challenge verification. */
  webhook_verify_token?: string;
  /** Meta Graph API version (e.g. 'v23.0'). */
  api_version?: string;
  transport_mode?: TransportModeEnum;
  is_active?: boolean;
  is_default?: boolean;
}

/** Read serializer masking all encrypted Meta credentials. */
export interface WhatsAppIntegrationRequest {
  /** Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). */
  name: string;
  /** Meta WhatsApp Business Phone Number ID from App Dashboard > WhatsApp > API Setup. */
  phone_number_id: string;
  /** Optional Meta WhatsApp Business Account (WABA) ID. */
  waba_id?: string;
  /** Display phone number (e.g. '+15551234567'). */
  display_phone_number?: string;
  /** Meta Graph API version (e.g. 'v23.0'). */
  api_version?: string;
  transport_mode?: TransportModeEnum;
  is_active?: boolean;
  is_default?: boolean;
}

export interface WhatsAppMessageLog {
  id: string;
  /** Human-readable code (e.g. WAM001). */
  message_code: string;
  integration: string;
  contact: string | null;
  contact_email: string;
  template: string | null;
  campaign_session: string | null;
  conversation: string | null;
  media_asset: string | null;
  media_url: string;
  direction: DirectionEnum;
  recipient_phone: string;
  message_type: MessageTypeD88Enum;
  body: string;
  template_name: string;
  language_code: string;
  variables: unknown;
  meta_message_id: string;
  idempotency_key: string | null;
  status: WhatsAppMessageLogStatusEnum;
  delivered_at: string | null;
  read_at: string | null;
  response_payload: unknown;
  error_message: string;
  created_at: string;
  updated_at: string;
}

export type WhatsAppMessageLogStatusEnum = "PENDING" | "QUEUED" | "PROCESSING" | "SENT" | "DELIVERED" | "READ" | "FAILED" | "RECEIVED";

export interface WhatsAppMessageOverview {
  total_outbound: number;
  total_triggered: number;
  accepted_by_meta_pct: number;
  sent: number;
  delivered: number;
  read: number;
  failed: number;
  pending: number;
  inbound_received: number;
  delivery_rate_pct: number;
  read_rate_pct: number;
}

export interface WhatsAppReadKPI {
  read_count: number;
  read_rate_pct: number;
  delivered_count: number;
}

export interface WhatsAppScheduleSummaryRow {
  id: string;
  campaign_id: string;
  campaign_name: string;
  contact_group_id: string | null;
  contact_group_name: string | null;
  contacts_count: number;
  scheduled_at: string | null;
  status: string;
  view_schedule_url: string;
}

export interface WhatsAppSentKPI {
  sent_count: number;
  total_outbound: number;
}

export interface WhatsAppStatusBreakdown {
  total_messages: number;
  sent: number;
  delivered: number;
  read: number;
  sent_unconfirmed: number;
  not_delivered: number;
  failed: number;
  pending: number;
  sent_pct: number;
  not_delivered_pct: number;
  synced_at: string;
}

export interface WhatsAppTemplate {
  id: string;
  integration?: string | null;
  /** Meta template name (lowercase alphanumeric and underscores, e.g. 'order_update'). */
  name: string;
  category?: WhatsAppTemplateCategoryEnum;
  language_code?: string;
  status: WhatsAppTemplateStatusEnum;
  header_type?: HeaderTypeEnum;
  header_text?: string;
  media_asset?: string | null;
  header_media_url?: string;
  /** Template body using Meta positional placeholders such as {{1}}, {{2}}. */
  body_text: string;
  footer_text?: string;
  buttons?: unknown;
  sample_variables?: unknown;
  meta_template_id: string;
  rejection_reason: string;
  is_active?: boolean;
  created_at: string;
  updated_at: string;
}

export type WhatsAppTemplateCategoryEnum = "MARKETING" | "UTILITY" | "AUTHENTICATION";

export interface WhatsAppTemplatePreviewRequest {
  variables?: unknown;
}

export interface WhatsAppTemplateRequest {
  integration?: string | null;
  /** Meta template name (lowercase alphanumeric and underscores, e.g. 'order_update'). */
  name: string;
  category?: WhatsAppTemplateCategoryEnum;
  language_code?: string;
  header_type?: HeaderTypeEnum;
  header_text?: string;
  media_asset?: string | null;
  header_media_url?: string;
  /** Template body using Meta positional placeholders such as {{1}}, {{2}}. */
  body_text: string;
  footer_text?: string;
  buttons?: unknown;
  sample_variables?: unknown;
  is_active?: boolean;
}

export type WhatsAppTemplateStatusEnum = "DRAFT" | "PENDING" | "APPROVED" | "REJECTED" | "PAUSED" | "DISABLED";

export interface WhatsAppTemplateSyncRequest {
  integration_id?: string | null;
}

export interface WhatsAppTrendPoint {
  date: string;
  total: number;
  sent: number;
  delivered: number;
  read: number;
  failed: number;
}

export interface WhatsAppWebhookEvent {
  id: string;
  integration: string | null;
  event_type: string;
  phone_number_id: string;
  payload: unknown;
  status: WhatsAppWebhookEventStatusEnum;
  error_message: string;
  processed_at: string | null;
  created_at: string;
}

export type WhatsAppWebhookEventStatusEnum = "PENDING" | "PROCESSED" | "FAILED";
