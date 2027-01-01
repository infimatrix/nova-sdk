// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppScheduleSummaryRow model.
 *
 * @param id JSON property id.
 * @param campaignId JSON property campaign_id.
 * @param campaignName JSON property campaign_name.
 * @param contactGroupId JSON property contact_group_id.
 * @param contactGroupName JSON property contact_group_name.
 * @param contactsCount JSON property contacts_count.
 * @param scheduledAt JSON property scheduled_at.
 * @param status JSON property status.
 * @param viewScheduleUrl JSON property view_schedule_url.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppScheduleSummaryRow(
    @JsonProperty("id") String id,
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("contacts_count") Long contactsCount,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("status") String status,
    @JsonProperty("view_schedule_url") String viewScheduleUrl
) {
}
