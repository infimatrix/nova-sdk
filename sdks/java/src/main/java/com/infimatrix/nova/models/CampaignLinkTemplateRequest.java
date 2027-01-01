// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Shared validation for tenant-scoped template, contact_group, and contact_ids.
 *
 * @param templateId JSON property template_id. Optional.
 * @param newTemplate JSON property new_template. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignLinkTemplateRequest(
    @JsonProperty("template_id") String templateId,
    @JsonProperty("new_template") InlineCampaignTemplateRequest newTemplate
) {

    /** Returns a new builder for {@link CampaignLinkTemplateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link CampaignLinkTemplateRequest}. */
    public static final class Builder {
        private String templateId;
        private InlineCampaignTemplateRequest newTemplate;

        private Builder() {
        }

        /** Sets {@code template_id}. */
        public Builder templateId(String value) {
            this.templateId = value;
            return this;
        }

        /** Sets {@code new_template}. */
        public Builder newTemplate(InlineCampaignTemplateRequest value) {
            this.newTemplate = value;
            return this;
        }

        /** Builds the immutable request. */
        public CampaignLinkTemplateRequest build() {
            return new CampaignLinkTemplateRequest(templateId, newTemplate);
        }
    }
}
