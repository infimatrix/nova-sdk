// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param id JSON property id.
 * @param name JSON property name.
 * @param description JSON property description. Optional.
 * @param status JSON property status.
 * @param integration JSON property integration. Optional.
 * @param template JSON property template. Optional.
 * @param templateName JSON property template_name.
 * @param contactGroup JSON property contact_group. Optional.
 * @param contactGroupName JSON property contact_group_name.
 * @param groupName JSON property group_name.
 * @param contacts JSON property contacts. Optional.
 * @param contactCount JSON property contact_count.
 * @param mappedContactsCount JSON property mapped_contacts_count.
 * @param sentCount JSON property sent_count.
 * @param deliveredCount JSON property delivered_count.
 * @param readCount JSON property read_count.
 * @param failedCount JSON property failed_count.
 * @param messageType JSON property message_type. Optional.
 * @param bodyText JSON property body_text. Optional.
 * @param variables JSON property variables. Optional.
 * @param scheduledAt JSON property scheduled_at. Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param lastSentAt JSON property last_sent_at.
 * @param createdBy JSON property created_by.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaign(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("status") String status,
    @JsonProperty("integration") String integration,
    @JsonProperty("template") String template,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("contact_group") String contactGroup,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("group_name") String groupName,
    @JsonProperty("contacts") List<String> contacts,
    @JsonProperty("contact_count") Long contactCount,
    @JsonProperty("mapped_contacts_count") Long mappedContactsCount,
    @JsonProperty("sent_count") Long sentCount,
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("body_text") String bodyText,
    @JsonProperty("variables") Object variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("last_sent_at") String lastSentAt,
    @JsonProperty("created_by") String createdBy,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
