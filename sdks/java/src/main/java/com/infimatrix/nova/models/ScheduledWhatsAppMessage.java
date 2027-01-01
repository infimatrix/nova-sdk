// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param id JSON property id.
 * @param integration JSON property integration.
 * @param contact JSON property contact.
 * @param template JSON property template. Optional.
 * @param recipientPhone JSON property recipient_phone.
 * @param messageType JSON property message_type. Optional.
 * @param body JSON property body. Optional.
 * @param templateName JSON property template_name. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param variables JSON property variables. Optional.
 * @param mediaUrl JSON property media_url. Optional.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param status JSON property status.
 * @param messageLog JSON property message_log.
 * @param failureReason JSON property failure_reason.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ScheduledWhatsAppMessage(
    @JsonProperty("id") String id,
    @JsonProperty("integration") String integration,
    @JsonProperty("contact") String contact,
    @JsonProperty("template") String template,
    @JsonProperty("recipient_phone") String recipientPhone,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("body") String body,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables,
    @JsonProperty("media_url") String mediaUrl,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("status") String status,
    @JsonProperty("message_log") String messageLog,
    @JsonProperty("failure_reason") String failureReason,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
