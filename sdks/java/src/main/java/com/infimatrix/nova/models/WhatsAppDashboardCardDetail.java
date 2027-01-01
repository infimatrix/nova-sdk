// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * WhatsAppDashboardCardDetail model.
 *
 * @param cardType JSON property card_type.
 * @param title JSON property title.
 * @param description JSON property description.
 * @param range JSON property range.
 * @param total JSON property total.
 * @param pagination JSON property pagination.
 * @param summary JSON property summary.
 * @param exportCsvUrl JSON property export_csv_url.
 * @param exportPdfUrl JSON property export_pdf_url.
 * @param records JSON property records.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppDashboardCardDetail(
    @JsonProperty("card_type") String cardType,
    @JsonProperty("title") String title,
    @JsonProperty("description") String description,
    @JsonProperty("range") String range,
    @JsonProperty("total") Long total,
    @JsonProperty("pagination") Map<String, Object> pagination,
    @JsonProperty("summary") Map<String, Object> summary,
    @JsonProperty("export_csv_url") String exportCsvUrl,
    @JsonProperty("export_pdf_url") String exportPdfUrl,
    @JsonProperty("records") List<WhatsAppDashboardCardRecord> records
) {
}
