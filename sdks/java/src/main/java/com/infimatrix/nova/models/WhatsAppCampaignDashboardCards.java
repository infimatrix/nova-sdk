// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppCampaignDashboardCards model.
 *
 * @param contactsLinkedCount JSON property contacts_linked_count.
 * @param eligibleContactsCount JSON property eligible_contacts_count.
 * @param suppressedContactsCount JSON property suppressed_contacts_count.
 * @param estimatedRecipients JSON property estimated_recipients.
 * @param messagesSentCount JSON property messages_sent_count.
 * @param deliveredCount JSON property delivered_count.
 * @param readCount JSON property read_count.
 * @param failedCount JSON property failed_count.
 * @param deliveryRatePct JSON property delivery_rate_pct.
 * @param readRatePct JSON property read_rate_pct.
 * @param lastMessageSentOn JSON property last_message_sent_on.
 * @param status JSON property status.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignDashboardCards(
    @JsonProperty("contacts_linked_count") Long contactsLinkedCount,
    @JsonProperty("eligible_contacts_count") Long eligibleContactsCount,
    @JsonProperty("suppressed_contacts_count") Long suppressedContactsCount,
    @JsonProperty("estimated_recipients") Long estimatedRecipients,
    @JsonProperty("messages_sent_count") Long messagesSentCount,
    @JsonProperty("delivered_count") Long deliveredCount,
    @JsonProperty("read_count") Long readCount,
    @JsonProperty("failed_count") Long failedCount,
    @JsonProperty("delivery_rate_pct") Double deliveryRatePct,
    @JsonProperty("read_rate_pct") Double readRatePct,
    @JsonProperty("last_message_sent_on") String lastMessageSentOn,
    @JsonProperty("status") String status
) {
}
