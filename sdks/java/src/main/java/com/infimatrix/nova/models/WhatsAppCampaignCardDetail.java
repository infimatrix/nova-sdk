// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * WhatsAppCampaignCardDetail model.
 *
 * @param campaignId JSON property campaign_id.
 * @param campaignName JSON property campaign_name.
 * @param cardType JSON property card_type.
 * @param title JSON property title. Optional.
 * @param description JSON property description. Optional.
 * @param total JSON property total. Optional.
 * @param pagination JSON property pagination. Optional.
 * @param sessions JSON property sessions. Optional.
 * @param records JSON property records. Optional.
 * @param exportUrl JSON property export_url.
 * @param exportCsvUrl JSON property export_csv_url.
 * @param exportPdfUrl JSON property export_pdf_url.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignCardDetail(
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("card_type") String cardType,
    @JsonProperty("title") String title,
    @JsonProperty("description") String description,
    @JsonProperty("total") Long total,
    @JsonProperty("pagination") Map<String, Object> pagination,
    @JsonProperty("sessions") List<WhatsAppCampaignSessionSummaryRow> sessions,
    @JsonProperty("records") List<Map<String, Object>> records,
    @JsonProperty("export_url") String exportUrl,
    @JsonProperty("export_csv_url") String exportCsvUrl,
    @JsonProperty("export_pdf_url") String exportPdfUrl
) {
}
