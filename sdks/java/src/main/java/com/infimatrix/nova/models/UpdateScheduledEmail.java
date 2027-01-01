// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param scheduledAt Timestamp in UTC when this email should be dispatched Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param recipientName JSON property recipient_name. Optional.
 * @param recipientEmail JSON property recipient_email. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param subject JSON property subject. Optional.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param variables Variables passed to template placeholders upon delivery Optional.
 * @param providerId JSON property provider_id. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UpdateScheduledEmail(
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("recipient_name") String recipientName,
    @JsonProperty("recipient_email") String recipientEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("subject") String subject,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("variables") Object variables,
    @JsonProperty("provider_id") String providerId
) {
}
