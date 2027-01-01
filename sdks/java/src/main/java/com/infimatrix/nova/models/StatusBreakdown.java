// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * StatusBreakdown model.
 *
 * @param delivered JSON property delivered.
 * @param sentUnconfirmed JSON property sent_unconfirmed.
 * @param bounced JSON property bounced.
 * @param otherFailed JSON property other_failed.
 * @param processing JSON property processing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record StatusBreakdown(
    @JsonProperty("delivered") Long delivered,
    @JsonProperty("sent_unconfirmed") Long sentUnconfirmed,
    @JsonProperty("bounced") Long bounced,
    @JsonProperty("other_failed") Long otherFailed,
    @JsonProperty("processing") Long processing
) {
}
