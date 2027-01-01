// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PatchedWhatsAppIntegrationCreateUpdateRequest model.
 *
 * @param name Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp'). Optional.
 * @param phoneNumberId Meta WhatsApp Business Phone Number ID from App Dashboard &gt; WhatsApp &gt; API Setup. Optional.
 * @param wabaId Optional Meta WhatsApp Business Account (WABA) ID. Optional.
 * @param displayPhoneNumber Display phone number (e.g. '+15551234567'). Optional.
 * @param accessToken Meta Graph API System User / temporary access token. Optional.
 * @param appSecret Meta App Secret for X-Hub-Signature-256 webhook verification. Optional.
 * @param webhookVerifyToken Verify token for Meta GET webhook challenge verification. Optional.
 * @param apiVersion Meta Graph API version (e.g. 'v23.0'). Optional.
 * @param transportMode JSON property transport_mode. Optional.
 * @param isActive JSON property is_active. Optional.
 * @param isDefault JSON property is_default. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedWhatsAppIntegrationCreateUpdateRequest(
    @JsonProperty("name") String name,
    @JsonProperty("phone_number_id") String phoneNumberId,
    @JsonProperty("waba_id") String wabaId,
    @JsonProperty("display_phone_number") String displayPhoneNumber,
    @JsonProperty("access_token") String accessToken,
    @JsonProperty("app_secret") String appSecret,
    @JsonProperty("webhook_verify_token") String webhookVerifyToken,
    @JsonProperty("api_version") String apiVersion,
    @JsonProperty("transport_mode") String transportMode,
    @JsonProperty("is_active") Boolean isActive,
    @JsonProperty("is_default") Boolean isDefault
) {

    /** Returns a new builder for {@link PatchedWhatsAppIntegrationCreateUpdateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedWhatsAppIntegrationCreateUpdateRequest}. */
    public static final class Builder {
        private String name;
        private String phoneNumberId;
        private String wabaId;
        private String displayPhoneNumber;
        private String accessToken;
        private String appSecret;
        private String webhookVerifyToken;
        private String apiVersion;
        private String transportMode;
        private Boolean isActive;
        private Boolean isDefault;

        private Builder() {
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code phone_number_id}. */
        public Builder phoneNumberId(String value) {
            this.phoneNumberId = value;
            return this;
        }

        /** Sets {@code waba_id}. */
        public Builder wabaId(String value) {
            this.wabaId = value;
            return this;
        }

        /** Sets {@code display_phone_number}. */
        public Builder displayPhoneNumber(String value) {
            this.displayPhoneNumber = value;
            return this;
        }

        /** Sets {@code access_token}. */
        public Builder accessToken(String value) {
            this.accessToken = value;
            return this;
        }

        /** Sets {@code app_secret}. */
        public Builder appSecret(String value) {
            this.appSecret = value;
            return this;
        }

        /** Sets {@code webhook_verify_token}. */
        public Builder webhookVerifyToken(String value) {
            this.webhookVerifyToken = value;
            return this;
        }

        /** Sets {@code api_version}. */
        public Builder apiVersion(String value) {
            this.apiVersion = value;
            return this;
        }

        /** Sets {@code transport_mode}. */
        public Builder transportMode(String value) {
            this.transportMode = value;
            return this;
        }

        /** Sets {@code is_active}. */
        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        /** Sets {@code is_default}. */
        public Builder isDefault(Boolean value) {
            this.isDefault = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedWhatsAppIntegrationCreateUpdateRequest build() {
            return new PatchedWhatsAppIntegrationCreateUpdateRequest(name, phoneNumberId, wabaId, displayPhoneNumber, accessToken, appSecret, webhookVerifyToken, apiVersion, transportMode, isActive, isDefault);
        }
    }
}
