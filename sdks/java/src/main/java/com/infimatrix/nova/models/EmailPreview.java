// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * EmailPreview model.
 *
 * @param id JSON property id.
 * @param messageId JSON property message_id.
 * @param senderName JSON property sender_name.
 * @param senderEmail JSON property sender_email.
 * @param receiverName JSON property receiver_name.
 * @param receiverEmail JSON property receiver_email.
 * @param templateName JSON property template_name.
 * @param subject JSON property subject.
 * @param note JSON property note.
 * @param failureReason JSON property failure_reason.
 * @param status JSON property status.
 * @param attachments JSON property attachments.
 * @param createdAt JSON property created_at.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param metadata JSON property metadata. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record EmailPreview(
    @JsonProperty("id") String id,
    @JsonProperty("message_id") String messageId,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("receiver_name") String receiverName,
    @JsonProperty("receiver_email") String receiverEmail,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("subject") String subject,
    @JsonProperty("note") String note,
    @JsonProperty("failure_reason") String failureReason,
    @JsonProperty("status") String status,
    @JsonProperty("attachments") List<Map<String, Object>> attachments,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("metadata") Object metadata
) {
}
