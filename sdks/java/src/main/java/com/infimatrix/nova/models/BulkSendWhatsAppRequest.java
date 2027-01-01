// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * BulkSendWhatsAppRequest model.
 *
 * @param contactIds JSON property contact_ids.
 * @param integrationId JSON property integration_id. Optional.
 * @param messageType JSON property message_type. Optional.
 * @param message JSON property message. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param templateName JSON property template_name. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param variables JSON property variables. Optional.
 * @param asyncDispatch JSON property async_dispatch. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record BulkSendWhatsAppRequest(
    @JsonProperty("contact_ids") List<String> contactIds,
    @JsonProperty("integration_id") String integrationId,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("message") String message,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables,
    @JsonProperty("async_dispatch") Boolean asyncDispatch
) {

    /** Returns a new builder for {@link BulkSendWhatsAppRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link BulkSendWhatsAppRequest}. */
    public static final class Builder {
        private List<String> contactIds;
        private String integrationId;
        private String messageType;
        private String message;
        private String templateId;
        private String templateName;
        private String languageCode;
        private Object variables;
        private Boolean asyncDispatch;

        private Builder() {
        }

        /** Sets {@code contact_ids}. */
        public Builder contactIds(List<String> value) {
            this.contactIds = value;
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

        /** Sets {@code async_dispatch}. */
        public Builder asyncDispatch(Boolean value) {
            this.asyncDispatch = value;
            return this;
        }

        /** Builds the immutable request. */
        public BulkSendWhatsAppRequest build() {
            return new BulkSendWhatsAppRequest(contactIds, integrationId, messageType, message, templateId, templateName, languageCode, variables, asyncDispatch);
        }
    }
}
