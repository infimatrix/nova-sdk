// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * AITemplateGenerateRequestRequest model.
 *
 * @param prompt Natural-language description of the desired email template.
 * @param tone Tone of voice for the generated email copy. * `professional` - Professional * `friendly` - Friendly * `formal` - Formal * `casual` - Casual * `urgent` - Urgent * `persuasive` - Persuasive * `informative` - Informative Optional.
 * @param language Target language code (e.g. 'en', 'es', 'fr', 'de'). Optional.
 * @param targetAudience Target audience or demographic (e.g. 'Enterprise buyers', 'New signups'). Optional.
 * @param actionTypes Category tags for the template (e.g. ['Onboarding', 'Transactional']). Optional.
 * @param includePlaceholders Whether to extract and include dynamic variable placeholders. Optional.
 * @param saveAsDraft Whether to immediately persist the generated template as a DRAFT. Optional.
 * @param templateName Optional custom name override for the generated template. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AITemplateGenerateRequestRequest(
    @JsonProperty("prompt") String prompt,
    @JsonProperty("tone") String tone,
    @JsonProperty("language") String language,
    @JsonProperty("target_audience") String targetAudience,
    @JsonProperty("action_types") List<String> actionTypes,
    @JsonProperty("include_placeholders") Boolean includePlaceholders,
    @JsonProperty("save_as_draft") Boolean saveAsDraft,
    @JsonProperty("template_name") String templateName
) {

    /** Returns a new builder for {@link AITemplateGenerateRequestRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link AITemplateGenerateRequestRequest}. */
    public static final class Builder {
        private String prompt;
        private String tone;
        private String language;
        private String targetAudience;
        private List<String> actionTypes;
        private Boolean includePlaceholders;
        private Boolean saveAsDraft;
        private String templateName;

        private Builder() {
        }

        /** Sets {@code prompt}. */
        public Builder prompt(String value) {
            this.prompt = value;
            return this;
        }

        /** Sets {@code tone}. */
        public Builder tone(String value) {
            this.tone = value;
            return this;
        }

        /** Sets {@code language}. */
        public Builder language(String value) {
            this.language = value;
            return this;
        }

        /** Sets {@code target_audience}. */
        public Builder targetAudience(String value) {
            this.targetAudience = value;
            return this;
        }

        /** Sets {@code action_types}. */
        public Builder actionTypes(List<String> value) {
            this.actionTypes = value;
            return this;
        }

        /** Sets {@code include_placeholders}. */
        public Builder includePlaceholders(Boolean value) {
            this.includePlaceholders = value;
            return this;
        }

        /** Sets {@code save_as_draft}. */
        public Builder saveAsDraft(Boolean value) {
            this.saveAsDraft = value;
            return this;
        }

        /** Sets {@code template_name}. */
        public Builder templateName(String value) {
            this.templateName = value;
            return this;
        }

        /** Builds the immutable request. */
        public AITemplateGenerateRequestRequest build() {
            return new AITemplateGenerateRequestRequest(prompt, tone, language, targetAudience, actionTypes, includePlaceholders, saveAsDraft, templateName);
        }
    }
}
