// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppDeliveredKPI model.
 *
 * @param deliveredCount JSON property delivered_count.
 * @param deliveryRatePct JSON property delivery_rate_pct.
 * @param sentCount JSON property sent_count.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppDeliveredKPI(
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("delivery_rate_pct") Double deliveryRatePct,
    @JsonProperty("sent_count") Long sentCount
) {
}
