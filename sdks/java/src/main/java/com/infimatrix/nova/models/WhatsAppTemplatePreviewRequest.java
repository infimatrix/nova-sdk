// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppTemplatePreviewRequest model.
 *
 * @param variables JSON property variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppTemplatePreviewRequest(
    @JsonProperty("variables") Object variables
) {

    /** Returns a new builder for {@link WhatsAppTemplatePreviewRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link WhatsAppTemplatePreviewRequest}. */
    public static final class Builder {
        private Object variables;

        private Builder() {
        }

        /** Sets {@code variables}. */
        public Builder variables(Object value) {
            this.variables = value;
            return this;
        }

        /** Builds the immutable request. */
        public WhatsAppTemplatePreviewRequest build() {
            return new WhatsAppTemplatePreviewRequest(variables);
        }
    }
}
