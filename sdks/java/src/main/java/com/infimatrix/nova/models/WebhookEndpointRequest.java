// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebhookEndpointRequest model.
 *
 * @param name JSON property name.
 * @param url JSON property url.
 * @param events List of subscribed event keys e.g. ['contact.created', 'email.delivered'] Optional.
 * @param isActive JSON property is_active. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WebhookEndpointRequest(
    @JsonProperty("name") String name,
    @JsonProperty("url") String url,
    @JsonProperty("events") Object events,
    @JsonProperty("is_active") Boolean isActive
) {

    /** Returns a new builder for {@link WebhookEndpointRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link WebhookEndpointRequest}. */
    public static final class Builder {
        private String name;
        private String url;
        private Object events;
        private Boolean isActive;

        private Builder() {
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code url}. */
        public Builder url(String value) {
            this.url = value;
            return this;
        }

        /** Sets {@code events}. */
        public Builder events(Object value) {
            this.events = value;
            return this;
        }

        /** Sets {@code is_active}. */
        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        /** Builds the immutable request. */
        public WebhookEndpointRequest build() {
            return new WebhookEndpointRequest(name, url, events, isActive);
        }
    }
}
