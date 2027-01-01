// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * HealthCheckResponse model.
 *
 * @param status Overall system health status ('ok' or 'degraded'). * `ok` - ok * `degraded` - degraded
 * @param database Database connectivity status ('healthy' or 'unhealthy'). * `healthy` - healthy * `unhealthy` - unhealthy
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record HealthCheckResponse(
    @JsonProperty("status") String status,
    @JsonProperty("database") String database
) {
}
