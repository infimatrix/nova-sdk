// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppAcceptedByMetaKPI model.
 *
 * @param acceptedByMetaPct JSON property accepted_by_meta_pct.
 * @param acceptedCount JSON property accepted_count.
 * @param totalTriggered JSON property total_triggered.
 * @param failedCount JSON property failed_count.
 * @param pendingCount JSON property pending_count.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppAcceptedByMetaKPI(
    @JsonProperty("accepted_by_meta_pct") Double acceptedByMetaPct,
    @JsonProperty("accepted_count") Long acceptedCount,
    @JsonProperty("total_triggered") Long totalTriggered,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("pending_count") Long pendingCount
) {
}
