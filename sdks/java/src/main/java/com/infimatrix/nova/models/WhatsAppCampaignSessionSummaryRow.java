// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppCampaignSessionSummaryRow model.
 *
 * @param id JSON property id.
 * @param sessionId JSON property session_id.
 * @param sessionNumber JSON property session_number.
 * @param status JSON property status.
 * @param contactGroupId JSON property contact_group_id.
 * @param contactGroupName JSON property contact_group_name.
 * @param audienceSegment JSON property audience_segment.
 * @param totalRecipients JSON property total_recipients.
 * @param sentCount JSON property sent_count.
 * @param deliveredCount JSON property delivered_count.
 * @param readCount JSON property read_count.
 * @param failedCount JSON property failed_count.
 * @param scheduledAt JSON property scheduled_at.
 * @param sentAt JSON property sent_at.
 * @param createdAt JSON property created_at.
 * @param timestamp JSON property timestamp.
 * @param exportUrl JSON property export_url.
 * @param exportCsvUrl JSON property export_csv_url.
 * @param exportPdfUrl JSON property export_pdf_url.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignSessionSummaryRow(
    @JsonProperty("id") String id,
    @JsonProperty("session_id") String sessionId,
    @JsonProperty("session_number") Long sessionNumber,
    @JsonProperty("status") String status,
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("audience_segment") String audienceSegment,
    @JsonProperty("total_recipients") Long totalRecipients,
    @JsonProperty("sent_count") Long sentCount,
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("sent_at") String sentAt,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("timestamp") String timestamp,
    @JsonProperty("export_url") String exportUrl,
    @JsonProperty("export_csv_url") String exportCsvUrl,
    @JsonProperty("export_pdf_url") String exportPdfUrl
) {
}
