// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PatchedWhatsAppCannedReplyRequest model.
 *
 * @param title JSON property title. Optional.
 * @param shortcut JSON property shortcut. Optional.
 * @param body JSON property body. Optional.
 * @param category JSON property category. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedWhatsAppCannedReplyRequest(
    @JsonProperty("title") String title,
    @JsonProperty("shortcut") String shortcut,
    @JsonProperty("body") String body,
    @JsonProperty("category") String category
) {

    /** Returns a new builder for {@link PatchedWhatsAppCannedReplyRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedWhatsAppCannedReplyRequest}. */
    public static final class Builder {
        private String title;
        private String shortcut;
        private String body;
        private String category;

        private Builder() {
        }

        /** Sets {@code title}. */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /** Sets {@code shortcut}. */
        public Builder shortcut(String value) {
            this.shortcut = value;
            return this;
        }

        /** Sets {@code body}. */
        public Builder body(String value) {
            this.body = value;
            return this;
        }

        /** Sets {@code category}. */
        public Builder category(String value) {
            this.category = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedWhatsAppCannedReplyRequest build() {
            return new PatchedWhatsAppCannedReplyRequest(title, shortcut, body, category);
        }
    }
}
