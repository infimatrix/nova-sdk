// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * CampaignCustomGroupResponse model.
 *
 * @param campaignId JSON property campaign_id.
 * @param campaignName JSON property campaign_name.
 * @param templateId JSON property template_id.
 * @param templateName JSON property template_name.
 * @param fileName JSON property file_name.
 * @param customGroupFileName JSON property custom_group_file_name.
 * @param updatedAt JSON property updated_at.
 * @param isCampaignOnly JSON property is_campaign_only.
 * @param addedToMainContacts JSON property added_to_main_contacts.
 * @param headers JSON property headers.
 * @param rows JSON property rows.
 * @param variables JSON property variables.
 * @param exportColumns JSON property export_columns.
 * @param recipientsCount JSON property recipients_count.
 * @param records JSON property records.
 * @param exportTemplateUrl JSON property export_template_url.
 * @param uploadedCount JSON property uploaded_count. Optional.
 * @param errors JSON property errors. Optional.
 * @param message JSON property message. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CampaignCustomGroupResponse(
    @JsonProperty("campaign_id") String campaignId,
    @JsonProperty("campaign_name") String campaignName,
    @JsonProperty("template_id") String templateId,
    @JsonProperty("template_name") String templateName,
    @JsonProperty("file_name") String fileName,
    @JsonProperty("custom_group_file_name") String customGroupFileName,
    @JsonProperty("updated_at") String updatedAt,
    @JsonProperty("is_campaign_only") Boolean isCampaignOnly,
    @JsonProperty("added_to_main_contacts") Boolean addedToMainContacts,
    @JsonProperty("headers") List<String> headers,
    @JsonProperty("rows") List<CampaignCustomGroupRow> rows,
    @JsonProperty("variables") List<Map<String, Object>> variables,
    @JsonProperty("export_columns") List<String> exportColumns,
    @JsonProperty("recipients_count") Long recipientsCount,
    @JsonProperty("records") List<Map<String, Object>> records,
    @JsonProperty("export_template_url") String exportTemplateUrl,
    @JsonProperty("uploaded_count") Long uploadedCount,
    @JsonProperty("errors") List<Map<String, Object>> errors,
    @JsonProperty("message") String message
) {
}
