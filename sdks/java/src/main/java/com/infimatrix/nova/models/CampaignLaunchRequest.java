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
 * @param subject JSON property subject. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param providerId JSON property provider_id. Optional.
 * @param variables JSON property variables. Optional.
 * @param scheduledAt JSON property scheduled_at. Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignLaunchRequest(
    @JsonProperty("attachments") List<String> attachments,
    @JsonProperty("subject") String subject,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("provider_id") String providerId,
    @JsonProperty("variables") Map<String, Object> variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone
) {

    /** Returns a new builder for {@link CampaignLaunchRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link CampaignLaunchRequest}. */
    public static final class Builder {
        private List<String> attachments;
        private String subject;
        private String senderEmail;
        private String senderName;
        private String providerId;
        private Map<String, Object> variables;
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;

        private Builder() {
        }

        /** Sets {@code attachments}. */
        public Builder attachments(List<String> value) {
            this.attachments = value;
            return this;
        }

        /** Sets {@code subject}. */
        public Builder subject(String value) {
            this.subject = value;
            return this;
        }

        /** Sets {@code sender_email}. */
        public Builder senderEmail(String value) {
            this.senderEmail = value;
            return this;
        }

        /** Sets {@code sender_name}. */
        public Builder senderName(String value) {
            this.senderName = value;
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

        /** Builds the immutable request. */
        public CampaignLaunchRequest build() {
            return new CampaignLaunchRequest(attachments, subject, senderEmail, senderName, providerId, variables, scheduledAt, cronExpression, recurrence, timezone);
        }
    }
}
