// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * DeliveryEventIngestRequest model.
 *
 * @param emailMessageId JSON property email_message_id. Optional.
 * @param messageCode JSON property message_code. Optional.
 * @param vendorMessageId JSON property vendor_message_id. Optional.
 * @param recipientEmail JSON property recipient_email. Optional.
 * @param eventType JSON property event_type.
 * @param providerEventId JSON property provider_event_id. Optional.
 * @param reason JSON property reason. Optional.
 * @param isPermanentBounce JSON property is_permanent_bounce. Optional.
 * @param rawPayload JSON property raw_payload. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DeliveryEventIngestRequest(
    @JsonProperty("email_message_id") String emailMessageId,
    @JsonProperty("message_code") String messageCode,
    @JsonProperty("vendor_message_id") String vendorMessageId,
    @JsonProperty("recipient_email") String recipientEmail,
    @JsonProperty("event_type") String eventType,
    @JsonProperty("provider_event_id") String providerEventId,
    @JsonProperty("reason") String reason,
    @JsonProperty("is_permanent_bounce") Boolean isPermanentBounce,
    @JsonProperty("raw_payload") Map<String, Object> rawPayload
) {

    /** Returns a new builder for {@link DeliveryEventIngestRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link DeliveryEventIngestRequest}. */
    public static final class Builder {
        private String emailMessageId;
        private String messageCode;
        private String vendorMessageId;
        private String recipientEmail;
        private String eventType;
        private String providerEventId;
        private String reason;
        private Boolean isPermanentBounce;
        private Map<String, Object> rawPayload;

        private Builder() {
        }

        /** Sets {@code email_message_id}. */
        public Builder emailMessageId(String value) {
            this.emailMessageId = value;
            return this;
        }

        /** Sets {@code message_code}. */
        public Builder messageCode(String value) {
            this.messageCode = value;
            return this;
        }

        /** Sets {@code vendor_message_id}. */
        public Builder vendorMessageId(String value) {
            this.vendorMessageId = value;
            return this;
        }

        /** Sets {@code recipient_email}. */
        public Builder recipientEmail(String value) {
            this.recipientEmail = value;
            return this;
        }

        /** Sets {@code event_type}. */
        public Builder eventType(String value) {
            this.eventType = value;
            return this;
        }

        /** Sets {@code provider_event_id}. */
        public Builder providerEventId(String value) {
            this.providerEventId = value;
            return this;
        }

        /** Sets {@code reason}. */
        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /** Sets {@code is_permanent_bounce}. */
        public Builder isPermanentBounce(Boolean value) {
            this.isPermanentBounce = value;
            return this;
        }

        /** Sets {@code raw_payload}. */
        public Builder rawPayload(Map<String, Object> value) {
            this.rawPayload = value;
            return this;
        }

        /** Builds the immutable request. */
        public DeliveryEventIngestRequest build() {
            return new DeliveryEventIngestRequest(emailMessageId, messageCode, vendorMessageId, recipientEmail, eventType, providerEventId, reason, isPermanentBounce, rawPayload);
        }
    }
}
