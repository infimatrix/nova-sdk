// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Serializer for the existing AuditEvent model.
 *
 * @param id JSON property id.
 * @param user JSON property user.
 * @param userEmail JSON property user_email.
 * @param action JSON property action.
 * @param resourceType JSON property resource_type.
 * @param resourceId JSON property resource_id.
 * @param changes JSON property changes.
 * @param ipAddress JSON property ip_address.
 * @param createdAt JSON property created_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AuditEvent(
    @JsonProperty("id") String id,
    @JsonProperty("user") String user,
    @JsonProperty("user_email") String userEmail,
    @JsonProperty("action") String action,
    @JsonProperty("resource_type") String resourceType,
    @JsonProperty("resource_id") String resourceId,
    @JsonProperty("changes") Object changes,
    @JsonProperty("ip_address") String ipAddress,
    @JsonProperty("created_at") String createdAt
) {
}
