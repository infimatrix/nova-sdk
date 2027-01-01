// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * InvitationCreateRequest model.
 *
 * @param email JSON property email.
 * @param role JSON property role. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record InvitationCreateRequest(
    @JsonProperty("email") String email,
    @JsonProperty("role") String role
) {

    /** Returns a new builder for {@link InvitationCreateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link InvitationCreateRequest}. */
    public static final class Builder {
        private String email;
        private String role;

        private Builder() {
        }

        /** Sets {@code email}. */
        public Builder email(String value) {
            this.email = value;
            return this;
        }

        /** Sets {@code role}. */
        public Builder role(String value) {
            this.role = value;
            return this;
        }

        /** Builds the immutable request. */
        public InvitationCreateRequest build() {
            return new InvitationCreateRequest(email, role);
        }
    }
}
