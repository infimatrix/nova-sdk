// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppTemplateSyncRequest model.
 *
 * @param integrationId JSON property integration_id. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppTemplateSyncRequest(
    @JsonProperty("integration_id") String integrationId
) {

    /** Returns a new builder for {@link WhatsAppTemplateSyncRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link WhatsAppTemplateSyncRequest}. */
    public static final class Builder {
        private String integrationId;

        private Builder() {
        }

        /** Sets {@code integration_id}. */
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /** Builds the immutable request. */
        public WhatsAppTemplateSyncRequest build() {
            return new WhatsAppTemplateSyncRequest(integrationId);
        }
    }
}
