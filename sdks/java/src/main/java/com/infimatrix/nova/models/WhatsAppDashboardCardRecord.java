// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppDashboardCardRecord model.
 *
 * @param id JSON property id.
 * @param contactId JSON property contact_id.
 * @param recipient JSON property recipient.
 * @param recipientPhone JSON property recipient_phone.
 * @param recipientName JSON property recipient_name.
 * @param templateOrCode JSON property template_or_code.
 * @param templateName JSON property template_name.
 * @param messageCode JSON property message_code.
 * @param sentByNumber JSON property sent_by_number.
 * @param status JSON property status.
 * @param metaMessageId JSON property meta_message_id.
 * @param deliveredAt JSON property delivered_at.
 * @param readAt JSON property read_at.
 * @param timestamp JSON property timestamp.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppDashboardCardRecord(
    @JsonProperty("id") String id,
    @JsonProperty("contact_id") String contactId,
    @JsonProperty("recipient") String recipient,
    @JsonProperty("recipient_phone") String recipientPhone,
    @JsonProperty("recipient_name") String recipientName,
    @JsonProperty("template_or_code") String templateOrCode,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("message_code") String messageCode,
    @JsonProperty("sent_by_number") String sentByNumber,
    @JsonProperty("status") String status,
    @JsonProperty("meta_message_id") String metaMessageId,
    @JsonProperty("delivered_at") String deliveredAt,
    @JsonProperty("read_at") String readAt,
    @JsonProperty("timestamp") String timestamp
) {
}
