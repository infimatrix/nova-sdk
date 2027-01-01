// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * WhatsAppAnalyticsResponse model.
 *
 * @param totalContacts JSON property total_contacts.
 * @param whatsappOptedInContacts JSON property whatsapp_opted_in_contacts.
 * @param totalMessages JSON property total_messages.
 * @param sentCount JSON property sent_count.
 * @param deliveredCount JSON property delivered_count.
 * @param readCount JSON property read_count.
 * @param failedCount JSON property failed_count.
 * @param acceptedRate JSON property accepted_rate.
 * @param deliveryRate JSON property delivery_rate.
 * @param readRate JSON property read_rate.
 * @param kpiDescriptions JSON property kpi_descriptions.
 * @param messageOverview JSON property message_overview.
 * @param statusBreakdown JSON property status_breakdown.
 * @param trends JSON property trends.
 * @param engagementTrends JSON property engagement_trends.
 * @param trendsTotals JSON property trends_totals.
 * @param campaignSummary JSON property campaign_summary.
 * @param scheduleSummary JSON property schedule_summary.
 * @param recentFailedMessages JSON property recent_failed_messages.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppAnalyticsResponse(
    @JsonProperty("total_contacts") Long totalContacts,
    @JsonProperty("whatsapp_opted_in_contacts") Long whatsappOptedInContacts,
    @JsonProperty("total_messages") Long totalMessages,
    @JsonProperty("sent_count") Long sentCount,
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("accepted_rate") Double acceptedRate,
    @JsonProperty("delivery_rate") Double deliveryRate,
    @JsonProperty("read_rate") Double readRate,
    @JsonProperty("kpi_descriptions") Map<String, Object> kpiDescriptions,
    @JsonProperty("message_overview") WhatsAppMessageOverview messageOverview,
    @JsonProperty("status_breakdown") WhatsAppStatusBreakdown statusBreakdown,
    @JsonProperty("trends") List<WhatsAppTrendPoint> trends,
    @JsonProperty("engagement_trends") List<WhatsAppTrendPoint> engagementTrends,
    @JsonProperty("trends_totals") Map<String, Object> trendsTotals,
    @JsonProperty("campaign_summary") List<WhatsAppCampaignSummaryRow> campaignSummary,
    @JsonProperty("schedule_summary") List<WhatsAppScheduleSummaryRow> scheduleSummary,
    @JsonProperty("recent_failed_messages") List<Map<String, Object>> recentFailedMessages
) {
}
