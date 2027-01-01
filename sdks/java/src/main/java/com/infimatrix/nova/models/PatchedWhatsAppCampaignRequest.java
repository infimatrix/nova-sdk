// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param name JSON property name. Optional.
 * @param description JSON property description. Optional.
 * @param integration JSON property integration. Optional.
 * @param template JSON property template. Optional.
 * @param contactGroup JSON property contact_group. Optional.
 * @param contacts JSON property contacts. Optional.
 * @param messageType JSON property message_type. Optional.
 * @param bodyText JSON property body_text. Optional.
 * @param variables JSON property variables. Optional.
 * @param scheduledAt JSON property scheduled_at. Optional.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedWhatsAppCampaignRequest(
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("integration") String integration,
    @JsonProperty("template") String template,
    @JsonProperty("contact_group") String contactGroup,
    @JsonProperty("contacts") List<String> contacts,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("body_text") String bodyText,
    @JsonProperty("variables") Object variables,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone
) {

    /** Returns a new builder for {@link PatchedWhatsAppCampaignRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedWhatsAppCampaignRequest}. */
    public static final class Builder {
        private String name;
        private String description;
        private String integration;
        private String template;
        private String contactGroup;
        private List<String> contacts;
        private String messageType;
        private String bodyText;
        private Object variables;
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;

        private Builder() {
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code description}. */
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /** Sets {@code integration}. */
        public Builder integration(String value) {
            this.integration = value;
            return this;
        }

        /** Sets {@code template}. */
        public Builder template(String value) {
            this.template = value;
            return this;
        }

        /** Sets {@code contact_group}. */
        public Builder contactGroup(String value) {
            this.contactGroup = value;
            return this;
        }

        /** Sets {@code contacts}. */
        public Builder contacts(List<String> value) {
            this.contacts = value;
            return this;
        }

        /** Sets {@code message_type}. */
        public Builder messageType(String value) {
            this.messageType = value;
            return this;
        }

        /** Sets {@code body_text}. */
        public Builder bodyText(String value) {
            this.bodyText = value;
            return this;
        }

        /** Sets {@code variables}. */
        public Builder variables(Object value) {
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
        public PatchedWhatsAppCampaignRequest build() {
            return new PatchedWhatsAppCampaignRequest(name, description, integration, template, contactGroup, contacts, messageType, bodyText, variables, scheduledAt, cronExpression, recurrence, timezone);
        }
    }
}
