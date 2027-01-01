// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * UnifiedScheduledItem model.
 *
 * @param id JSON property id.
 * @param channel JSON property channel.
 * @param itemType JSON property item_type.
 * @param title JSON property title.
 * @param campaignId JSON property campaign_id.
 * @param campaignName JSON property campaign_name.
 * @param recipient JSON property recipient.
 * @param contactGroupName JSON property contact_group_name.
 * @param contactsCount JSON property contacts_count.
 * @param status JSON property status.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression.
 * @param recurrence JSON property recurrence.
 * @param timezone JSON property timezone.
 * @param createdAt JSON property created_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record UnifiedScheduledItem(
    @JsonProperty("id") String id,
    @JsonProperty("channel") String channel,
    @JsonProperty("item_type") String itemType,
    @JsonProperty("title") String title,
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("recipient") String recipient,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("contacts_count") Long contactsCount,
    @JsonProperty("status") String status,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("created_at") String createdAt
) {
}
