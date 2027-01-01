// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Serializer for Campaign table rows &amp; basic representation:
 *
 * @param id JSON property id.
 * @param name JSON property name.
 * @param description JSON property description.
 * @param status JSON property status.
 * @param templateId JSON property template_id.
 * @param templateName JSON property template_name.
 * @param contactGroupId JSON property contact_group_id.
 * @param contactGroupName JSON property contact_group_name.
 * @param customGroupFileName JSON property custom_group_file_name.
 * @param customGroupContactsCount JSON property custom_group_contacts_count.
 * @param linkedContactsCount JSON property linked_contacts_count.
 * @param sentEmailsCount JSON property sent_emails_count.
 * @param subject JSON property subject.
 * @param senderEmail JSON property sender_email.
 * @param senderName JSON property sender_name.
 * @param variables JSON property variables.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression.
 * @param recurrence JSON property recurrence.
 * @param timezone JSON property timezone.
 * @param lastSentAt JSON property last_sent_at.
 * @param lastEdited JSON property last_edited.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignList(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("status") String status,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_group_name") String contactGroupName,
    @JsonProperty("custom_group_file_name") String customGroupFileName,
    @JsonProperty("custom_group_contacts_count") Long customGroupContactsCount,
    @JsonProperty("linked_contacts_count") Long linkedContactsCount,
    @JsonProperty("sent_emails_count") Long sentEmailsCount,
    @JsonProperty("subject") String subject,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("variables") Object variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("last_sent_at") String lastSentAt,
    @JsonProperty("last_edited") String lastEdited,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
