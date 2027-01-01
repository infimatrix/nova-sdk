// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * CampaignPreviewRequestRequest model.
 *
 * @param subject JSON property subject. Optional.
 * @param variables JSON property variables. Optional.
 * @param contactId JSON property contact_id. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignPreviewRequestRequest(
    @JsonProperty("subject") String subject,
    @JsonProperty("variables") Map<String, Object> variables,
    @JsonProperty("contact_id") String contactId
) {

    /** Returns a new builder for {@link CampaignPreviewRequestRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link CampaignPreviewRequestRequest}. */
    public static final class Builder {
        private String subject;
        private Map<String, Object> variables;
        private String contactId;

        private Builder() {
        }

        /** Sets {@code subject}. */
        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Map<String, Object> value) {
            this.variables = value;
            return this;
        }

        /** Sets {@code contact_id}. */
        public Builder contactId(String value) {
            this.contactId = value;
            return this;
        }

        /** Builds the immutable request. */
        public CampaignPreviewRequestRequest build() {
            return new CampaignPreviewRequestRequest(subject, variables, contactId);
        }
    }
}
