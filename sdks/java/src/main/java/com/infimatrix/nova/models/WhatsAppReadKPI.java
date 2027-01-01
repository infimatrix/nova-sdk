// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppReadKPI model.
 *
 * @param readCount JSON property read_count.
 * @param readRatePct JSON property read_rate_pct.
 * @param deliveredCount JSON property delivered_count.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppReadKPI(
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("read_rate_pct") Double readRatePct,
    @JsonProperty("delivered_count") Long deliveredCount
) {
}
