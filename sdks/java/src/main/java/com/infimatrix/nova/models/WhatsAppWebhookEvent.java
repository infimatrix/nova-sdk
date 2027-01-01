// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppWebhookEvent model.
 *
 * @param id JSON property id.
 * @param integration JSON property integration.
 * @param eventType JSON property event_type.
 * @param phoneNumberId JSON property phone_number_id.
 * @param payload JSON property payload.
 * @param status JSON property status.
 * @param errorMessage JSON property error_message.
 * @param processedAt JSON property processed_at.
 * @param createdAt JSON property created_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppWebhookEvent(
    @JsonProperty("id") String id,
    @JsonProperty("integration") String integration,
    @JsonProperty("event_type") String eventType,
    @JsonProperty("phone_number_id") String phoneNumberId,
    @JsonProperty("payload") Object payload,
    @JsonProperty("status") String status,
    @JsonProperty("error_message") String errorMessage,
    @JsonProperty("processed_at") String processedAt,
    @JsonProperty("created_at") String createdAt
) {
}
