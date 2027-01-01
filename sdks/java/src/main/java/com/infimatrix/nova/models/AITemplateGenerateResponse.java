// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * AITemplateGenerateResponse model.
 *
 * @param name Generated or provided template name.
 * @param subject Generated email subject line.
 * @param htmlContent Sanitized, responsive HTML email body.
 * @param textContent Plain-text alternative email body.
 * @param actionTypes Suggested category tags for the template.
 * @param placeholders Dynamic variable placeholders discovered or defined for the template.
 * @param designConfig Suggested styling and color palette settings. Optional.
 * @param savedTemplate Persisted Template entity if save_as_draft was True, else null. Optional.
 * @param usage Metadata regarding the generation provider and token usage. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AITemplateGenerateResponse(
    @JsonProperty("name") String name,
    @JsonProperty("subject") String subject,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("action_types") List<String> actionTypes,
    @JsonProperty("placeholders") List<AITemplatePlaceholder> placeholders,
    @JsonProperty("design_config") Map<String, Object> designConfig,
    @JsonProperty("saved_template") Template savedTemplate,
    @JsonProperty("usage") Map<String, Object> usage
) {
}
