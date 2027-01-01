// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param integrationId JSON property integration_id. Optional.
 * @param contactId JSON property contact_id. Optional.
 * @param template JSON property template. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param messageType JSON property message_type. Optional.
 * @param body JSON property body. Optional.
 * @param templateName JSON property template_name. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param variables JSON property variables. Optional.
 * @param mediaUrl JSON property media_url. Optional.
 * @param scheduledAt JSON property scheduled_at. Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedScheduledWhatsAppMessageRequest(
    @JsonProperty("integration_id") String integrationId,
    @JsonProperty("contact_id") String contactId,
    @JsonProperty("template") String template,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("body") String body,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("variables") Object variables,
    @JsonProperty("media_url") String mediaUrl,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone
) {

    /** Returns a new builder for {@link PatchedScheduledWhatsAppMessageRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedScheduledWhatsAppMessageRequest}. */
    public static final class Builder {
        private String integrationId;
        private String contactId;
        private String template;
        private String templateId;
        private String messageType;
        private String body;
        private String templateName;
        private String languageCode;
        private Object variables;
        private String mediaUrl;
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;

        private Builder() {
        }

        /** Sets {@code integration_id}. */
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /** Sets {@code contact_id}. */
        public Builder contactId(String value) {
            this.contactId = value;
            return this;
        }

        /** Sets {@code template}. */
        public Builder template(String value) {
            this.template = value;
            return this;
        }

        /** Sets {@code template_id}. */
        public Builder templateId(String value) {
            this.templateId = value;
            return this;
        }

        /** Sets {@code message_type}. */
        public Builder messageType(String value) {
            this.messageType = value;
            return this;
        }

        /** Sets {@code body}. */
        public Builder body(String value) {
            this.body = value;
            return this;
        }

        /** Sets {@code template_name}. */
        public Builder templateName(String value) {
            this.templateName = value;
            return this;
        }

        /** Sets {@code language_code}. */
        public Builder languageCode(String value) {
            this.languageCode = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Object value) {
            this.variables = value;
            return this;
        }

        /** Sets {@code media_url}. */
        public Builder mediaUrl(String value) {
            this.mediaUrl = value;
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
        public PatchedScheduledWhatsAppMessageRequest build() {
            return new PatchedScheduledWhatsAppMessageRequest(integrationId, contactId, template, templateId, messageType, body, templateName, languageCode, variables, mediaUrl, scheduledAt, cronExpression, recurrence, timezone);
        }
    }
}
