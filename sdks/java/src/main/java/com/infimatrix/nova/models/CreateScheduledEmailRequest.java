// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param attachments Optional list of email attachments (max 35 MB combined). Optional.
 * @param recipientEmail JSON property recipient_email.
 * @param recipientName JSON property recipient_name. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param subject JSON property subject. Optional.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param providerId JSON property provider_id. Optional.
 * @param variables JSON property variables. Optional.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param idempotencyKey JSON property idempotency_key. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CreateScheduledEmailRequest(
    @JsonProperty("attachments") List<String> attachments,
    @JsonProperty("recipient_email") String recipientEmail,
    @JsonProperty("recipient_name") String recipientName,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("subject") String subject,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("provider_id") String providerId,
    @JsonProperty("variables") Map<String, Object> variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("idempotency_key") String idempotencyKey
) {

    /** Returns a new builder for {@link CreateScheduledEmailRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link CreateScheduledEmailRequest}. */
    public static final class Builder {
        private List<String> attachments;
        private String recipientEmail;
        private String recipientName;
        private String senderName;
        private String senderEmail;
        private String subject;
        private String htmlContent;
        private String textContent;
        private String templateId;
        private String providerId;
        private Map<String, Object> variables;
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;
        private String idempotencyKey;

        private Builder() {
        }

        /** Sets {@code attachments}. */
        public Builder attachments(List<String> value) {
            this.attachments = value;
            return this;
        }

        /** Sets {@code recipient_email}. */
        public Builder recipientEmail(String value) {
            this.recipientEmail = value;
            return this;
        }

        /** Sets {@code recipient_name}. */
        public Builder recipientName(String value) {
            this.recipientName = value;
            return this;
        }

        /** Sets {@code sender_name}. */
        public Builder senderName(String value) {
            this.senderName = value;
            return this;
        }

        /** Sets {@code sender_email}. */
        public Builder senderEmail(String value) {
            this.senderEmail = value;
            return this;
        }

        /** Sets {@code subject}. */
        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        /** Sets {@code html_content}. */
        public Builder htmlContent(String value) {
            this.htmlContent = value;
            return this;
        }

        /** Sets {@code text_content}. */
        public Builder textContent(String value) {
            this.textContent = value;
            return this;
        }

        /** Sets {@code template_id}. */
        public Builder templateId(String value) {
            this.templateId = value;
            return this;
        }

        /** Sets {@code provider_id}. */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Map<String, Object> value) {
            this.variables = value;
            return this;
        }

        /** Sets {@code scheduled_at}. */
        public Builder scheduledAt(String value) {
            this.scheduledAt = value;
            return this;
        }

        /** Sets {@code cron_expression}. */
        public Builder cronExpression(String value) {
            this.cronExpression = value;
            return this;
        }

        /** Sets {@code recurrence}. */
        public Builder recurrence(String value) {
            this.recurrence = value;
            return this;
        }

        /** Sets {@code timezone}. */
        public Builder timezone(String value) {
            this.timezone = value;
            return this;
        }

        /** Sets {@code idempotency_key}. */
        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        /** Builds the immutable request. */
        public CreateScheduledEmailRequest build() {
            return new CreateScheduledEmailRequest(attachments, recipientEmail, recipientName, senderName, senderEmail, subject, htmlContent, textContent, templateId, providerId, variables, scheduledAt, cronExpression, recurrence, timezone, idempotencyKey);
        }
    }
}
