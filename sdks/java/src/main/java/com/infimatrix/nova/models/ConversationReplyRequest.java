// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ConversationReplyRequest model.
 *
 * @param messageType JSON property message_type. Optional.
 * @param message JSON property message. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param templateName JSON property template_name. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param variables JSON property variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConversationReplyRequest(
    @JsonProperty("message_type") String messageType,
    @JsonProperty("message") String message,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables
) {

    /** Returns a new builder for {@link ConversationReplyRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link ConversationReplyRequest}. */
    public static final class Builder {
        private String messageType;
        private String message;
        private String templateId;
        private String templateName;
        private String languageCode;
        private Object variables;

        private Builder() {
        }

        /** Sets {@code message_type}. */
        public Builder messageType(String value) {
            this.messageType = value;
            return this;
        }

        /** Sets {@code message}. */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** Sets {@code template_id}. */
        public Builder templateId(String value) {
            this.templateId = value;
            return this;
        }

        /** Sets {@code template_name}. */
        public Builder templateName(String value) {
            this.templateName = value;
            return this;
        }

        /** Sets {@code language_code}. */
        public Builder languageCode(String value) {
            this.languageCode = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Object value) {
            this.variables = value;
            return this;
        }

        /** Builds the immutable request. */
        public ConversationReplyRequest build() {
            return new ConversationReplyRequest(messageType, message, templateId, templateName, languageCode, variables);
        }
    }
}
