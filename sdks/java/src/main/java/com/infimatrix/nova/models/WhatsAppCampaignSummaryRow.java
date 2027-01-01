// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppCampaignSummaryRow model.
 *
 * @param id JSON property id.
 * @param campaignId JSON property campaign_id.
 * @param name JSON property name.
 * @param campaignName JSON property campaign_name.
 * @param status JSON property status.
 * @param messageType JSON property message_type.
 * @param mappedContacts JSON property mapped_contacts.
 * @param mappedContactsCount JSON property mapped_contacts_count.
 * @param messagesSent JSON property messages_sent.
 * @param messagesSentCount JSON property messages_sent_count.
 * @param lastSentAt JSON property last_sent_at.
 * @param createdAt JSON property created_at.
 * @param viewCampaignUrl JSON property view_campaign_url.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignSummaryRow(
    @JsonProperty("id") String id,
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("name") String name,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("status") String status,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("mapped_contacts") Long mappedContacts,
    @JsonProperty("mapped_contacts_count") Long mappedContactsCount,
    @JsonProperty("messages_sent") Long messagesSent,
    @JsonProperty("messages_sent_count") Long messagesSentCount,
    @JsonProperty("last_sent_at") String lastSentAt,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("view_campaign_url") String viewCampaignUrl
) {
}
