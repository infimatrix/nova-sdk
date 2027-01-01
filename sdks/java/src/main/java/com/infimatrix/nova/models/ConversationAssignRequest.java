// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * ConversationAssignRequest model.
 *
 * @param userId JSON property user_id. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ConversationAssignRequest(
    @JsonProperty("user_id") String userId
) {

    /** Returns a new builder for {@link ConversationAssignRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link ConversationAssignRequest}. */
    public static final class Builder {
        private String userId;

        private Builder() {
        }

        /** Sets {@code user_id}. */
        public Builder userId(String value) {
            this.userId = value;
            return this;
        }

        /** Builds the immutable request. */
        public ConversationAssignRequest build() {
            return new ConversationAssignRequest(userId);
        }
    }
}
