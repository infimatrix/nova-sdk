// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Inline HTML template creation payload during Campaign creation or template linking.
 *
 * @param layoutKey Optional starter layout key from GET /api/v1/templates/layouts/. Optional.
 * @param name JSON property name.
 * @param subject JSON property subject. Optional.
 * @param description JSON property description. Optional.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param actionTypes JSON property action_types. Optional.
 * @param designConfig JSON property design_config. Optional.
 * @param placeholders JSON property placeholders. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InlineCampaignTemplate(
    @JsonProperty("layout_key") String layoutKey,
    @JsonProperty("name") String name,
    @JsonProperty("subject") String subject,
    @JsonProperty("description") String description,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("action_types") List<String> actionTypes,
    @JsonProperty("design_config") Map<String, Object> designConfig,
    @JsonProperty("placeholders") List<TemplatePlaceholder> placeholders
) {
}
