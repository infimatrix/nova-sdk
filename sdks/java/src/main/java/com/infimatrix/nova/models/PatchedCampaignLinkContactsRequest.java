// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Shared validation for tenant-scoped template, contact_group, and contact_ids.
 *
 * @param contactGroupId JSON property contact_group_id. Optional.
 * @param contactIds JSON property contact_ids. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedCampaignLinkContactsRequest(
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_ids") List<String> contactIds
) {

    /** Returns a new builder for {@link PatchedCampaignLinkContactsRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedCampaignLinkContactsRequest}. */
    public static final class Builder {
        private String contactGroupId;
        private List<String> contactIds;

        private Builder() {
        }

        /** Sets {@code contact_group_id}. */
        public Builder contactGroupId(String value) {
            this.contactGroupId = value;
            return this;
        }

        /** Sets {@code contact_ids}. */
        public Builder contactIds(List<String> value) {
            this.contactIds = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedCampaignLinkContactsRequest build() {
            return new PatchedCampaignLinkContactsRequest(contactGroupId, contactIds);
        }
    }
}
