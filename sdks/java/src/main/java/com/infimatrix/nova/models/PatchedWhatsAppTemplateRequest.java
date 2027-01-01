// AUTO-GENERATED from openapi/nova-api.yaml by scripts/gen_java_models.py.
// Do not edit by hand; run the script to regenerate.

package com.infimatrix.nova.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PatchedWhatsAppTemplateRequest model.
 *
 * @param integration JSON property integration. Optional.
 * @param name Meta template name (lowercase alphanumeric and underscores, e.g. 'order_update'). Optional.
 * @param category JSON property category. Optional.
 * @param languageCode JSON property language_code. Optional.
 * @param headerType JSON property header_type. Optional.
 * @param headerText JSON property header_text. Optional.
 * @param mediaAsset JSON property media_asset. Optional.
 * @param headerMediaUrl JSON property header_media_url. Optional.
 * @param bodyText Template body using Meta positional placeholders such as {{1}}, {{2}}. Optional.
 * @param footerText JSON property footer_text. Optional.
 * @param buttons JSON property buttons. Optional.
 * @param sampleVariables JSON property sample_variables. Optional.
 * @param isActive JSON property is_active. Optional.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PatchedWhatsAppTemplateRequest(
    @JsonProperty("integration") String integration,
    @JsonProperty("name") String name,
    @JsonProperty("category") String category,
    @JsonProperty("language_code") String languageCode,
    @JsonProperty("header_type") String headerType,
    @JsonProperty("header_text") String headerText,
    @JsonProperty("media_asset") String mediaAsset,
    @JsonProperty("header_media_url") String headerMediaUrl,
    @JsonProperty("body_text") String bodyText,
    @JsonProperty("footer_text") String footerText,
    @JsonProperty("buttons") Object buttons,
    @JsonProperty("sample_variables") Object sampleVariables,
    @JsonProperty("is_active") Boolean isActive
) {

    /** Returns a new builder for {@link PatchedWhatsAppTemplateRequest}. */
    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder for {@link PatchedWhatsAppTemplateRequest}. */
    public static final class Builder {
        private String integration;
        private String name;
        private String category;
        private String languageCode;
        private String headerType;
        private String headerText;
        private String mediaAsset;
        private String headerMediaUrl;
        private String bodyText;
        private String footerText;
        private Object buttons;
        private Object sampleVariables;
        private Boolean isActive;

        private Builder() {
        }

        /** Sets {@code integration}. */
        public Builder integration(String value) {
            this.integration = value;
            return this;
        }

        /** Sets {@code name}. */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** Sets {@code category}. */
        public Builder category(String value) {
            this.category = value;
            return this;
        }

        /** Sets {@code language_code}. */
        public Builder languageCode(String value) {
            this.languageCode = value;
            return this;
        }

        /** Sets {@code header_type}. */
        public Builder headerType(String value) {
            this.headerType = value;
            return this;
        }

        /** Sets {@code header_text}. */
        public Builder headerText(String value) {
            this.headerText = value;
            return this;
        }

        /** Sets {@code media_asset}. */
        public Builder mediaAsset(String value) {
            this.mediaAsset = value;
            return this;
        }

        /** Sets {@code header_media_url}. */
        public Builder headerMediaUrl(String value) {
            this.headerMediaUrl = value;
            return this;
        }

        /** Sets {@code body_text}. */
        public Builder bodyText(String value) {
            this.bodyText = value;
            return this;
        }

        /** Sets {@code footer_text}. */
        public Builder footerText(String value) {
            this.footerText = value;
            return this;
        }

        /** Sets {@code buttons}. */
        public Builder buttons(Object value) {
            this.buttons = value;
            return this;
        }

        /** Sets {@code sample_variables}. */
        public Builder sampleVariables(Object value) {
            this.sampleVariables = value;
            return this;
        }

        /** Sets {@code is_active}. */
        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        /** Builds the immutable request. */
        public PatchedWhatsAppTemplateRequest build() {
            return new PatchedWhatsAppTemplateRequest(integration, name, category, languageCode, headerType, headerText, mediaAsset, headerMediaUrl, bodyText, footerText, buttons, sampleVariables, isActive);
        }
    }
}
