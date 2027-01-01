// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param scheduledAt Timestamp in UTC when this email should be dispatched Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 * @param recipientName JSON property recipient_name. Optional.
 * @param recipientEmail JSON property recipient_email. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param subject JSON property subject. Optional.
 * @param htmlContent JSON property html_content. Optional.
 * @param textContent JSON property text_content. Optional.
 * @param variables Variables passed to template placeholders upon delivery Optional.
 * @param providerId JSON property provider_id. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedUpdateScheduledEmailRequest(
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("recipient_name") String recipientName,
    @JsonProperty("recipient_email") String recipientEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("subject") String subject,
    @JsonProperty("html_content") String htmlContent,
    @JsonProperty("text_content") String textContent,
    @JsonProperty("variables") Object variables,
    @JsonProperty("provider_id") String providerId
) {

    /** Returns a new builder for {@link PatchedUpdateScheduledEmailRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedUpdateScheduledEmailRequest}. */
    public static final class Builder {
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;
        private String recipientName;
        private String recipientEmail;
        private String senderName;
        private String senderEmail;
        private String subject;
        private String htmlContent;
        private String textContent;
        private Object variables;
        private String providerId;

        private Builder() {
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

        /** Sets {@code recipient_name}. */
        public Builder recipientName(String value) {
            this.recipientName = value;
            return this;
        }

        /** Sets {@code recipient_email}. */
        public Builder recipientEmail(String value) {
            this.recipientEmail = value;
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

        /** Sets {@code variables}. */
        public Builder variables(Object value) {
            this.variables = value;
            return this;
        }

        /** Sets {@code provider_id}. */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedUpdateScheduledEmailRequest build() {
            return new PatchedUpdateScheduledEmailRequest(scheduledAt, cronExpression, recurrence, timezone, recipientName, recipientEmail, senderName, senderEmail, subject, htmlContent, textContent, variables, providerId);
        }
    }
}
