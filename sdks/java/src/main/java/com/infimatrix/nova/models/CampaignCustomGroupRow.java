// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * CampaignCustomGroupRow model.
 *
 * @param id JSON property id.
 * @param email JSON property email.
 * @param variables JSON property variables.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignCustomGroupRow(
    @JsonProperty("id") String id,
    @JsonProperty("email") String email,
    @JsonProperty("variables") Map<String, Object> variables
) {
}
