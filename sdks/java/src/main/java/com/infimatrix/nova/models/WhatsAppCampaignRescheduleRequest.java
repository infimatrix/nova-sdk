// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DRF serializer mixin validating cron_expression, recurrence, and timezone.
 *
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression. Optional.
 * @param recurrence JSON property recurrence. Optional.
 * @param timezone JSON property timezone. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignRescheduleRequest(
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone
) {

    /** Returns a new builder for {@link WhatsAppCampaignRescheduleRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link WhatsAppCampaignRescheduleRequest}. */
    public static final class Builder {
        private String scheduledAt;
        private String cronExpression;
        private String recurrence;
        private String timezone;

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

        /** Builds the immutable request. */
        public WhatsAppCampaignRescheduleRequest build() {
            return new WhatsAppCampaignRescheduleRequest(scheduledAt, cronExpression, recurrence, timezone);
        }
    }
}
