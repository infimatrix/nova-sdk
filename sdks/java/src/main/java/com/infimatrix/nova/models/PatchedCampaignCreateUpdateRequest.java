// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Create or update a Campaign. Supports selecting an existing template (`template_id`)
 *
 * @param name JSON property name. Optional.
 * @param description JSON property description. Optional.
 * @param status JSON property status. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param newTemplate JSON property new_template. Optional.
 * @param contactGroupId JSON property contact_group_id. Optional.
 * @param contactIds JSON property contact_ids. Optional.
 * @param subject JSON property subject. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param variables JSON property variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedCampaignCreateUpdateRequest(
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("status") String status,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("new_template") InlineCampaignTemplateRequest newTemplate,
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_ids") List<String> contactIds,
    @JsonProperty("subject") String subject,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("variables") Map<String, Object> variables
) {

    /** Returns a new builder for {@link PatchedCampaignCreateUpdateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedCampaignCreateUpdateRequest}. */
    public static final class Builder {
        private String name;
        private String description;
        private String status;
        private String templateId;
        private InlineCampaignTemplateRequest newTemplate;
        private String contactGroupId;
        private List<String> contactIds;
        private String subject;
        private String senderEmail;
        private String senderName;
        private Map<String, Object> variables;

        private Builder() {
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code description}. */
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /** Sets {@code status}. */
        public Builder status(String value) {
            this.status = value;
            return this;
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

        /** Sets {@code contact_group_id}. */
        public Builder contactGroupId(String value) {
            this.contactGroupId = value;
            return this;
        }

        /** Sets {@code contact_ids}. */
        public Builder contactIds(List<String> value) {
            this.contactIds = value;
            return this;
        }

        /** Sets {@code subject}. */
        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        /** Sets {@code sender_email}. */
        public Builder senderEmail(String value) {
            this.senderEmail = value;
            return this;
        }

        /** Sets {@code sender_name}. */
        public Builder senderName(String value) {
            this.senderName = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Map<String, Object> value) {
            this.variables = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedCampaignCreateUpdateRequest build() {
            return new PatchedCampaignCreateUpdateRequest(name, description, status, templateId, newTemplate, contactGroupId, contactIds, subject, senderEmail, senderName, variables);
        }
    }
}
