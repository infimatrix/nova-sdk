// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * SendWhatsAppMessageRequest model.
 *
 * @param contactId UUID or phone_number of an existing Contact in the shared contacts database.
 * @param integrationId JSON property integration_id. Optional.
 * @param messageType JSON property message_type. Optional.
 * @param message JSON property message. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param templateName JSON property template_name. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param variables JSON property variables. Optional.
 * @param mediaAssetId JSON property media_asset_id. Optional.
 * @param mediaUrl JSON property media_url. Optional.
 * @param asyncDispatch JSON property async_dispatch. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SendWhatsAppMessageRequest(
    @JsonProperty("contact_id") String contactId,
    @JsonProperty("integration_id") String integrationId,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("message") String message,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables,
    @JsonProperty("media_asset_id") String mediaAssetId,
    @JsonProperty("media_url") String mediaUrl,
    @JsonProperty("async_dispatch") Boolean asyncDispatch
) {

    /** Returns a new builder for {@link SendWhatsAppMessageRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link SendWhatsAppMessageRequest}. */
    public static final class Builder {
        private String contactId;
        private String integrationId;
        private String messageType;
        private String message;
        private String templateId;
        private String templateName;
        private String languageCode;
        private Object variables;
        private String mediaAssetId;
        private String mediaUrl;
        private Boolean asyncDispatch;

        private Builder() {
        }

        /** Sets {@code contact_id}. */
        public Builder contactId(String value) {
            this.contactId = value;
            return this;
        }

        /** Sets {@code integration_id}. */
        public Builder integrationId(String value) {
            this.integrationId = value;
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

        /** Sets {@code media_asset_id}. */
        public Builder mediaAssetId(String value) {
            this.mediaAssetId = value;
            return this;
        }

        /** Sets {@code media_url}. */
        public Builder mediaUrl(String value) {
            this.mediaUrl = value;
            return this;
        }

        /** Sets {@code async_dispatch}. */
        public Builder asyncDispatch(Boolean value) {
            this.asyncDispatch = value;
            return this;
        }

        /** Builds the immutable request. */
        public SendWhatsAppMessageRequest build() {
            return new SendWhatsAppMessageRequest(contactId, integrationId, messageType, message, templateId, templateName, languageCode, variables, mediaAssetId, mediaUrl, asyncDispatch);
        }
    }
}
