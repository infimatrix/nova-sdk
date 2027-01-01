// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppTrendPoint model.
 *
 * @param date JSON property date.
 * @param total JSON property total.
 * @param sent JSON property sent.
 * @param delivered JSON property delivered.
 * @param read JSON property read.
 * @param failed JSON property failed.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppTrendPoint(
    @JsonProperty("date") String date,
    @JsonProperty("total") Long total,
    @JsonProperty("sent") Long sent,
    @JsonProperty("delivered") Long delivered,
    @JsonProperty("read") Long read,
    @JsonProperty("failed") Long failed
) {
}
