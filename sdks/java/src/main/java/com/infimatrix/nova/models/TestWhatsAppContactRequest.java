// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * TestWhatsAppContactRequest model.
 *
 * @param contactId UUID or phone_number of an existing Contact in the tenant's contacts database.
 * @param messageType Use 'text' (within 24h window) or 'template' (e.g. 'hello_world'). * `text` - Text * `template` - Template * `image` - Image * `document` - Document * `video` - Video Optional.
 * @param message Text body when message_type='text'. Optional.
 * @param previewUrl JSON property preview_url. Optional.
 * @param templateName Approved Meta template name when message_type='template'. Optional.
 * @param languageCode Template language code (e.g. 'en_US'). Optional.
 * @param variables JSON property variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record TestWhatsAppContactRequest(
    @JsonProperty("contact_id") String contactId,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("message") String message,
    @JsonProperty("preview_url") Boolean previewUrl,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables
) {

    /** Returns a new builder for {@link TestWhatsAppContactRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link TestWhatsAppContactRequest}. */
    public static final class Builder {
        private String contactId;
        private String messageType;
        private String message;
        private Boolean previewUrl;
        private String templateName;
        private String languageCode;
        private Object variables;

        private Builder() {
        }

        /** Sets {@code contact_id}. */
        public Builder contactId(String value) {
            this.contactId = value;
            return this;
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

        /** Sets {@code preview_url}. */
        public Builder previewUrl(Boolean value) {
            this.previewUrl = value;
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
        public TestWhatsAppContactRequest build() {
            return new TestWhatsAppContactRequest(contactId, messageType, message, previewUrl, templateName, languageCode, variables);
        }
    }
}
