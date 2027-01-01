// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * CampaignSummaryRow model.
 *
 * @param id JSON property id.
 * @param campaignId JSON property campaign_id.
 * @param campaignName JSON property campaign_name.
 * @param name JSON property name.
 * @param status JSON property status.
 * @param mappedContactsCount JSON property mapped_contacts_count.
 * @param emailsSentCount JSON property emails_sent_count.
 * @param lastEmailSentOn JSON property last_email_sent_on.
 * @param updatedAt JSON property updated_at.
 * @param viewCampaignUrl JSON property view_campaign_url.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignSummaryRow(
    @JsonProperty("id") String id,
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("name") String name,
    @JsonProperty("status") String status,
    @JsonProperty("mapped_contacts_count") Long mappedContactsCount,
    @JsonProperty("emails_sent_count") Long emailsSentCount,
    @JsonProperty("last_email_sent_on") String lastEmailSentOn,
    @JsonProperty("updated_at") String updatedAt,
    @JsonProperty("view_campaign_url") String viewCampaignUrl
) {
}
