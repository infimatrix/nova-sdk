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
public record InlineCampaignTemplateRequest(
    @JsonProperty("layout_key") String layoutKey,
    @JsonProperty("name") String name,
    @JsonProperty("subject") String subject,
    @JsonProperty("description") String description,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("action_types") List<String> actionTypes,
    @JsonProperty("design_config") Map<String, Object> designConfig,
    @JsonProperty("placeholders") List<TemplatePlaceholderRequest> placeholders
) {

    /** Returns a new builder for {@link InlineCampaignTemplateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link InlineCampaignTemplateRequest}. */
    public static final class Builder {
        private String layoutKey;
        private String name;
        private String subject;
        private String description;
        private String htmlContent;
        private String textContent;
        private List<String> actionTypes;
        private Map<String, Object> designConfig;
        private List<TemplatePlaceholderRequest> placeholders;

        private Builder() {
        }

        /** Sets {@code layout_key}. */
        public Builder layoutKey(String value) {
            this.layoutKey = value;
            return this;
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code subject}. */
        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        /** Sets {@code description}. */
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /** Sets {@code html_content}. */
        public Builder htmlContent(String value) {
            this.htmlContent = value;
            return this;
        }

        /** Sets {@code text_content}. */
        public Builder textContent(String value) {
            this.textContent = value;
            return this;
        }

        /** Sets {@code action_types}. */
        public Builder actionTypes(List<String> value) {
            this.actionTypes = value;
            return this;
        }

        /** Sets {@code design_config}. */
        public Builder designConfig(Map<String, Object> value) {
            this.designConfig = value;
            return this;
        }

        /** Sets {@code placeholders}. */
        public Builder placeholders(List<TemplatePlaceholderRequest> value) {
            this.placeholders = value;
            return this;
        }

        /** Builds the immutable request. */
        public InlineCampaignTemplateRequest build() {
            return new InlineCampaignTemplateRequest(layoutKey, name, subject, description, htmlContent, textContent, actionTypes, designConfig, placeholders);
        }
    }
}
