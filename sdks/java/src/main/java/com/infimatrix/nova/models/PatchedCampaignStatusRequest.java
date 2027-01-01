// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PatchedCampaignStatusRequest model.
 *
 * @param status JSON property status. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedCampaignStatusRequest(
    @JsonProperty("status") String status
) {

    /** Returns a new builder for {@link PatchedCampaignStatusRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedCampaignStatusRequest}. */
    public static final class Builder {
        private String status;

        private Builder() {
        }

        /** Sets {@code status}. */
        public Builder status(String value) {
            this.status = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedCampaignStatusRequest build() {
            return new PatchedCampaignStatusRequest(status);
        }
    }
}
