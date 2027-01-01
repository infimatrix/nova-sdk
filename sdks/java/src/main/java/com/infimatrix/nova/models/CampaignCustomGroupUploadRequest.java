// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Multipart CSV or Excel (.xlsx) upload payload for Custom Parameterised Contact Group.
 *
 * @param replace Replace existing custom parameterised recipients for this campaign (default: true). Optional.
 * @param variables Optional comma-separated custom variable names required in addition to linked template and saved campaign variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignCustomGroupUploadRequest(
    @JsonProperty("replace") Boolean replace,
    @JsonProperty("variables") String variables
) {

    /** Returns a new builder for {@link CampaignCustomGroupUploadRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link CampaignCustomGroupUploadRequest}. */
    public static final class Builder {
        private Boolean replace;
        private String variables;

        private Builder() {
        }

        /** Sets {@code replace}. */
        public Builder replace(Boolean value) {
            this.replace = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(String value) {
            this.variables = value;
            return this;
        }

        /** Builds the immutable request. */
        public CampaignCustomGroupUploadRequest build() {
            return new CampaignCustomGroupUploadRequest(replace, variables);
        }
    }
}
