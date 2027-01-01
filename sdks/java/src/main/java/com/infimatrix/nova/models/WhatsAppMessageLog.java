// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppMessageLog model.
 *
 * @param id JSON property id.
 * @param messageCode Human-readable code (e.g. WAM001).
 * @param integration JSON property integration.
 * @param contact JSON property contact.
 * @param contactEmail JSON property contact_email.
 * @param template JSON property template.
 * @param campaignSession JSON property campaign_session.
 * @param conversation JSON property conversation.
 * @param mediaAsset JSON property media_asset.
 * @param mediaUrl JSON property media_url.
 * @param direction JSON property direction.
 * @param recipientPhone JSON property recipient_phone.
 * @param messageType JSON property message_type.
 * @param body JSON property body.
 * @param templateName JSON property template_name.
 * @param languageCode JSON property language_code.
 * @param variables JSON property variables.
 * @param metaMessageId JSON property meta_message_id.
 * @param idempotencyKey JSON property idempotency_key.
 * @param status JSON property status.
 * @param deliveredAt JSON property delivered_at.
 * @param readAt JSON property read_at.
 * @param responsePayload JSON property response_payload.
 * @param errorMessage JSON property error_message.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppMessageLog(
    @JsonProperty("id") String id,
    @JsonProperty("message_code") String messageCode,
    @JsonProperty("integration") String integration,
    @JsonProperty("contact") String contact,
    @JsonProperty("contact_email") String contactEmail,
    @JsonProperty("template") String template,
    @JsonProperty("campaign_session") String campaignSession,
    @JsonProperty("conversation") String conversation,
    @JsonProperty("media_asset") String mediaAsset,
    @JsonProperty("media_url") String mediaUrl,
    @JsonProperty("direction") String direction,
    @JsonProperty("recipient_phone") String recipientPhone,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("body") String body,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables,
    @JsonProperty("meta_message_id") String metaMessageId,
    @JsonProperty("idempotency_key") String idempotencyKey,
    @JsonProperty("status") String status,
    @JsonProperty("delivered_at") String deliveredAt,
    @JsonProperty("read_at") String readAt,
    @JsonProperty("response_payload") Object responsePayload,
    @JsonProperty("error_message") String errorMessage,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
