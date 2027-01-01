// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * ScheduledEmail model.
 *
 * @param id JSON property id.
 * @param recipientName JSON property recipient_name. Optional.
 * @param recipientEmail JSON property recipient_email.
 * @param senderName JSON property sender_name. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param subject JSON property subject.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param template Optional template reference for dynamic generation Optional.
 * @param templateName JSON property template_name.
 * @param templateVersion JSON property template_version. Optional.
 * @param provider JSON property provider.
 * @param providerName JSON property provider_name.
 * @param providerType JSON property provider_type.
 * @param variables Variables passed to template placeholders upon delivery Optional.
 * @param scheduledAt Timestamp in UTC when this email should be dispatched
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param status JSON property status.
 * @param createdBy JSON property created_by.
 * @param createdByEmail JSON property created_by_email.
 * @param sentAt JSON property sent_at.
 * @param failureReason JSON property failure_reason.
 * @param emailMessage Associated dispatched EmailMessage audit log
 * @param emailMessageCode JSON property email_message_code.
 * @param idempotencyKey JSON property idempotency_key. Optional.
 * @param attachments JSON property attachments.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 * @param metadata JSON property metadata. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ScheduledEmail(
    @JsonProperty("id") String id,
    @JsonProperty("recipient_name") String recipientName,
    @JsonProperty("recipient_email") String recipientEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("subject") String subject,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("template") String template,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("template_version") String templateVersion,
    @JsonProperty("provider") String provider,
    @JsonProperty("provider_name") String providerName,
    @JsonProperty("provider_type") String providerType,
    @JsonProperty("variables") Object variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("status") String status,
    @JsonProperty("created_by") String createdBy,
    @JsonProperty("created_by_email") String createdByEmail,
    @JsonProperty("sent_at") String sentAt,
    @JsonProperty("failure_reason") String failureReason,
    @JsonProperty("email_message") String emailMessage,
    @JsonProperty("email_message_code") String emailMessageCode,
    @JsonProperty("idempotency_key") String idempotencyKey,
    @JsonProperty("attachments") List<Map<String, Object>> attachments,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt,
    @JsonProperty("metadata") Object metadata
) {
}
