// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppMessageOverview model.
 *
 * @param totalOutbound JSON property total_outbound.
 * @param totalTriggered JSON property total_triggered.
 * @param acceptedByMetaPct JSON property accepted_by_meta_pct.
 * @param sent JSON property sent.
 * @param delivered JSON property delivered.
 * @param read JSON property read.
 * @param failed JSON property failed.
 * @param pending JSON property pending.
 * @param inboundReceived JSON property inbound_received.
 * @param deliveryRatePct JSON property delivery_rate_pct.
 * @param readRatePct JSON property read_rate_pct.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppMessageOverview(
    @JsonProperty("total_outbound") Long totalOutbound,
    @JsonProperty("total_triggered") Long totalTriggered,
    @JsonProperty("accepted_by_meta_pct") Double acceptedByMetaPct,
    @JsonProperty("sent") Long sent,
    @JsonProperty("delivered") Long delivered,
    @JsonProperty("read") Long read,
    @JsonProperty("failed") Long failed,
    @JsonProperty("pending") Long pending,
    @JsonProperty("inbound_received") Long inboundReceived,
    @JsonProperty("delivery_rate_pct") Double deliveryRatePct,
    @JsonProperty("read_rate_pct") Double readRatePct
) {
}
