// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppConversation model.
 *
 * @param id JSON property id.
 * @param integration JSON property integration.
 * @param contact JSON property contact.
 * @param contactName JSON property contact_name.
 * @param contactPhone JSON property contact_phone.
 * @param status JSON property status.
 * @param assignedTo JSON property assigned_to.
 * @param lastMessageAt JSON property last_message_at.
 * @param lastInboundAt Timestamp of last inbound message; determines 24-hour free-form reply window.
 * @param is24hWindowOpen JSON property is_24h_window_open.
 * @param windowExpiresAt JSON property window_expires_at.
 * @param unreadCount JSON property unread_count.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppConversation(
    @JsonProperty("id") String id,
    @JsonProperty("integration") String integration,
    @JsonProperty("contact") String contact,
    @JsonProperty("contact_name") String contactName,
    @JsonProperty("contact_phone") String contactPhone,
    @JsonProperty("status") String status,
    @JsonProperty("assigned_to") String assignedTo,
    @JsonProperty("last_message_at") String lastMessageAt,
    @JsonProperty("last_inbound_at") String lastInboundAt,
    @JsonProperty("is_24h_window_open") Boolean is24hWindowOpen,
    @JsonProperty("window_expires_at") String windowExpiresAt,
    @JsonProperty("unread_count") Long unreadCount,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
