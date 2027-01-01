// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppTemplate model.
 *
 * @param id JSON property id.
 * @param integration JSON property integration. Optional.
 * @param name Meta template name (lowercase alphanumeric and underscores, e.g. 'order_update').
 * @param category JSON property category. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param status JSON property status.
 * @param headerType JSON property header_type. Optional.
 * @param headerText JSON property header_text. Optional.
 * @param mediaAsset JSON property media_asset. Optional.
 * @param headerMediaUrl JSON property header_media_url. Optional.
 * @param bodyText Template body using Meta positional placeholders such as {{1}}, {{2}}.
 * @param footerText JSON property footer_text. Optional.
 * @param buttons JSON property buttons. Optional.
 * @param sampleVariables JSON property sample_variables. Optional.
 * @param metaTemplateId JSON property meta_template_id.
 * @param rejectionReason JSON property rejection_reason.
 * @param isActive JSON property is_active. Optional.
 * @param createdAt JSON property created_at.
 * @param updatedAt JSON property updated_at.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppTemplate(
    @JsonProperty("id") String id,
    @JsonProperty("integration") String integration,
    @JsonProperty("name") String name,
    @JsonProperty("category") String category,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("status") String status,
    @JsonProperty("header_type") String headerType,
    @JsonProperty("header_text") String headerText,
    @JsonProperty("media_asset") String mediaAsset,
    @JsonProperty("header_media_url") String headerMediaUrl,
    @JsonProperty("body_text") String bodyText,
    @JsonProperty("footer_text") String footerText,
    @JsonProperty("buttons") Object buttons,
    @JsonProperty("sample_variables") Object sampleVariables,
    @JsonProperty("meta_template_id") String metaTemplateId,
    @JsonProperty("rejection_reason") String rejectionReason,
    @JsonProperty("is_active") Boolean isActive,
    @JsonProperty("created_at") String createdAt,
    @JsonProperty("updated_at") String updatedAt
) {
}
