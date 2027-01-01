// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WhatsAppIntegrationCreateUpdate model.
 *
 * @param id JSON property id.
 * @param name Friendly label for this WhatsApp integration (e.g. 'Acme Support WhatsApp').
 * @param phoneNumberId Meta WhatsApp Business Phone Number ID from App Dashboard &gt; WhatsApp &gt; API Setup.
 * @param wabaId Optional Meta WhatsApp Business Account (WABA) ID. Optional.
 * @param displayPhoneNumber Display phone number (e.g. '+15551234567'). Optional.
 * @param apiVersion Meta Graph API version (e.g. 'v23.0'). Optional.
 * @param transportMode JSON property transport_mode. Optional.
 * @param isActive JSON property is_active. Optional.
 * @param isDefault JSON property is_default. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record WhatsAppIntegrationCreateUpdate(
    @JsonProperty("id") String id,
    @JsonProperty("name") String name,
    @JsonProperty("phone_number_id") String phoneNumberId,
    @JsonProperty("waba_id") String wabaId,
    @JsonProperty("display_phone_number") String displayPhoneNumber,
    @JsonProperty("api_version") String apiVersion,
    @JsonProperty("transport_mode") String transportMode,
    @JsonProperty("is_active") Boolean isActive,
    @JsonProperty("is_default") Boolean isDefault
) {
}
