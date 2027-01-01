// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppCampaignSession model.
 *
 * @param id JSON property id.
 * @param campaign JSON property campaign.
 * @param sessionNumber JSON property session_number.
 * @param status JSON property status.
 * @param template JSON property template.
 * @param contactGroup JSON property contact_group.
 * @param contactGroupName JSON property contact_group_name.
 * @param audienceSegment JSON property audience_segment.
 * @param totalRecipients JSON property total_recipients.
 * @param sentCount JSON property sent_count.
 * @param deliveredCount JSON property delivered_count.
 * @param readCount JSON property read_count.
 * @param failedCount JSON property failed_count.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression.
 * @param recurrence JSON property recurrence.
 * @param timezone JSON property timezone.
 * @param sentAt JSON property sent_at.
 * @param createdAt JSON property created_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignSession(
    @JsonProperty("id") String id,
    @JsonProperty("campaign") String campaign,
    @JsonProperty("session_number") Long sessionNumber,
    @JsonProperty("status") String status,
    @JsonProperty("template") String template,
    @JsonProperty("contact_group") String contactGroup,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("audience_segment") String audienceSegment,
    @JsonProperty("total_recipients") Long totalRecipients,
    @JsonProperty("sent_count") Long sentCount,
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("sent_at") String sentAt,
    @JsonProperty("created_at") String createdAt
) {
}
