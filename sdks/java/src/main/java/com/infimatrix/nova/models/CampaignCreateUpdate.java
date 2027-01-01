// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Create or update a Campaign. Supports selecting an existing template (`template_id`)
 *
 * @param name JSON property name.
 * @param description JSON property description. Optional.
 * @param status JSON property status. Optional.
 * @param templateId JSON property template_id. Optional.
 * @param newTemplate JSON property new_template. Optional.
 * @param contactGroupId JSON property contact_group_id. Optional.
 * @param contactIds JSON property contact_ids. Optional.
 * @param subject JSON property subject. Optional.
 * @param senderEmail JSON property sender_email. Optional.
 * @param senderName JSON property sender_name. Optional.
 * @param variables JSON property variables. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignCreateUpdate(
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("status") String status,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("new_template") InlineCampaignTemplate newTemplate,
    @JsonProperty("contact_group_id") String contactGroupId,
    @JsonProperty("contact_ids") List<String> contactIds,
    @JsonProperty("subject") String subject,
    @JsonProperty("sender_email") String senderEmail,
    @JsonProperty("sender_name") String senderName,
    @JsonProperty("variables") Map<String, Object> variables
) {
}
