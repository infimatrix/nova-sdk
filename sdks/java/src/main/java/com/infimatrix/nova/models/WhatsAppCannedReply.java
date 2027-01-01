// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppCannedReply model.
 *
 * @param id JSON property id.
 * @param title JSON property title.
 * @param shortcut JSON property shortcut. Optional.
 * @param body JSON property body.
 * @param category JSON property category. Optional.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCannedReply(
    @JsonProperty("id") String id,
    @JsonProperty("title") String title,
    @JsonProperty("shortcut") String shortcut,
    @JsonProperty("body") String body,
    @JsonProperty("category") String category,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
