// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DeliveryEvent model.
 *
 * @param id JSON property id.
 * @param emailMessage JSON property email_message.
 * @param eventType JSON property event_type.
 * @param providerEventId JSON property provider_event_id.
 * @param rawPayload JSON property raw_payload.
 * @param createdAt JSON property created_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DeliveryEvent(
    @JsonProperty("id") String id,
    @JsonProperty("email_message") String emailMessage,
    @JsonProperty("event_type") String eventType,
    @JsonProperty("provider_event_id") String providerEventId,
    @JsonProperty("raw_payload") Object rawPayload,
    @JsonProperty("created_at") String createdAt
) {
}
