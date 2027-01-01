// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * WhatsAppCampaignDashboard model.
 *
 * @param id JSON property id.
 * @param name JSON property name.
 * @param description JSON property description.
 * @param status JSON property status.
 * @param messageType JSON property message_type.
 * @param scheduledAt JSON property scheduled_at.
 * @param cronExpression JSON property cron_expression.
 * @param recurrence JSON property recurrence.
 * @param timezone JSON property timezone.
 * @param lastSentAt JSON property last_sent_at.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 * @param integration JSON property integration.
 * @param template JSON property template.
 * @param contactGroup JSON property contact_group.
 * @param cards JSON property cards.
 * @param kpiEndpoints JSON property kpi_endpoints.
 * @param sessions JSON property sessions.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppCampaignDashboard(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("status") String status,
    @JsonProperty("message_type") String messageType,
    @JsonProperty("scheduled_at") String scheduledAt,
    @JsonProperty("cron_expression") String cronExpression,
    @JsonProperty("recurrence") String recurrence,
    @JsonProperty("timezone") String timezone,
    @JsonProperty("last_sent_at") String lastSentAt,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt,
    @JsonProperty("integration") Map<String, Object> integration,
    @JsonProperty("template") Map<String, Object> template,
    @JsonProperty("contact_group") Map<String, Object> contactGroup,
    @JsonProperty("cards") WhatsAppCampaignDashboardCards cards,
    @JsonProperty("kpi_endpoints") Map<String, Object> kpiEndpoints,
    @JsonProperty("sessions") List<WhatsAppCampaignSessionSummaryRow> sessions
) {
}
