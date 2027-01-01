// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppStatusBreakdown model.
 *
 * @param totalMessages JSON property total_messages.
 * @param sent JSON property sent.
 * @param delivered JSON property delivered.
 * @param read JSON property read.
 * @param sentUnconfirmed JSON property sent_unconfirmed.
 * @param notDelivered JSON property not_delivered.
 * @param failed JSON property failed.
 * @param pending JSON property pending.
 * @param sentPct JSON property sent_pct.
 * @param notDeliveredPct JSON property not_delivered_pct.
 * @param syncedAt JSON property synced_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppStatusBreakdown(
    @JsonProperty("total_messages") Long totalMessages,
    @JsonProperty("sent") Long sent,
    @JsonProperty("delivered") Long delivered,
    @JsonProperty("read") Long read,
    @JsonProperty("sent_unconfirmed") Long sentUnconfirmed,
    @JsonProperty("not_delivered") Long notDelivered,
    @JsonProperty("failed") Long failed,
    @JsonProperty("pending") Long pending,
    @JsonProperty("sent_pct") Double sentPct,
    @JsonProperty("not_delivered_pct") Double notDeliveredPct,
    @JsonProperty("synced_at") String syncedAt
) {
}
