// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppSentKPI model.
 *
 * @param sentCount JSON property sent_count.
 * @param totalOutbound JSON property total_outbound.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppSentKPI(
    @JsonProperty("sent_count") Long sentCount,
    @JsonProperty("total_outbound") Long totalOutbound
) {
}
