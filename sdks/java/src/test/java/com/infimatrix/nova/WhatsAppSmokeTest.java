package com.infimatrix.nova;

import com.fasterxml.jackson.databind.JsonNode;
import com.infimatrix.nova.http.ApiRequest;
import com.infimatrix.nova.http.HttpMethod;
import com.infimatrix.nova.models.Contact;
import com.infimatrix.nova.models.Login;
import com.infimatrix.nova.models.TenantMembershipSummary;
import com.infimatrix.nova.models.UserMe;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Local smoke test that logs in with email and password and sends the WhatsApp template
 * {@code jaspers_market_order_confirmation_v1} with positional variables ({@code {{1}}},
 * {@code {{2}}}, {@code {{3}}}) to {@code 9123491234}.
 *
 * <p>Pass email and password as CLI arguments ({@code email password}) or environment
 * variables ({@code NOVA_EMAIL}, {@code NOVA_PASSWORD}).
 */
public final class WhatsAppSmokeTest {
    private static final String DEFAULT_TEMPLATE = "jaspers_market_order_confirmation_v1";
    private static final String DEFAULT_PHONE = "9123491234";

    private WhatsAppSmokeTest() {
    }

    /**
     * Logs in, resolves tenant, template, integration, and contact, then sends the WhatsApp message.
     *
     * @param args optional {@code [email, password]}.
     */
    public static void main(String[] args) {
        String baseUrl = envOrDefault("NOVA_BASE_URL", "https://dev.nova.infimatrix.com");
        String email = argOrEnv(args, 0, "NOVA_EMAIL");
        String password = argOrEnv(args, 1, "NOVA_PASSWORD");
        String templateName = envOrDefault("NOVA_TEMPLATE_NAME", DEFAULT_TEMPLATE);
        String phoneQuery = envOrDefault("NOVA_PHONE", DEFAULT_PHONE);

        Map<String, String> variables = Map.of(
                "1", envOrDefault("NOVA_VAR_1", "Sahil"),
                "2", envOrDefault("NOVA_VAR_2", "ORD-1042"),
                "3", envOrDefault("NOVA_VAR_3", "2027-01-01"));

        // 1. Log in with email & password
        NovaClient loginClient = NovaClient.builder()
                .baseUrl(baseUrl)
                .build();
        Login login = loginClient.auth().login(email, password);
        NovaClient authed = loginClient.withAccessToken(login.access());
        UserMe me = authed.auth().me();

        Map<String, String> tenants = collectTenants(me, login);
        if (tenants.isEmpty()) {
            throw new IllegalStateException("No tenants found for this account.");
        }

        // 2. Find the tenant that has the requested WhatsApp template
        NovaClient client = null;
        JsonNode template = null;
        for (Map.Entry<String, String> entry : tenants.entrySet()) {
            NovaClient candidate = authed.withTenant(entry.getKey());
            JsonNode found = findTemplate(candidate, templateName);
            if (found != null) {
                client = candidate;
                template = found;
                System.out.println("Using tenant: " + entry.getValue() + " (" + entry.getKey() + ")");
                break;
            }
        }
        if (client == null || template == null) {
            throw new IllegalStateException("WhatsApp template '" + templateName + "' not found in any tenant.");
        }

        String templateId = template.path("id").asText();
        String languageCode = template.path("language_code").asText("en_US");
        if (languageCode.isBlank()) {
            languageCode = "en_US";
        }
        System.out.println("Template: " + templateId
                + " | name=" + template.path("name").asText()
                + " | status=" + template.path("status").asText()
                + " | language=" + languageCode);

        // 3. Resolve integration_id (from template.integration or first active WhatsApp integration)
        String integrationId = resolveIntegrationId(client, template);
        System.out.println("Integration: " + integrationId);

        // 4. Resolve recipient contact_id (search Contacts for 8888094652, fallback to phone string)
        String contactId = resolveContactId(client, phoneQuery);
        System.out.println("Contact ID / Phone: " + contactId);

        // 5. Preview rendered body with {{1}}, {{2}}, {{3}}
        try {
            JsonNode preview = client.transport().send(
                    ApiRequest.of(HttpMethod.POST, "whatsapp/templates/{}/preview/", templateId)
                            .json(Map.of("variables", variables)),
                    JsonNode.class);
            System.out.println("Preview: " + preview.toPrettyString());
        } catch (RuntimeException ex) {
            System.out.println("Preview skipped: " + ex.getMessage());
        }

        // 6. Send WhatsApp template message (never auto-retry non-idempotent POSTs)
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("contact_id", contactId);
        payload.put("integration_id", integrationId);
        payload.put("message_type", "template");
        payload.put("template_id", templateId);
        payload.put("template_name", template.path("name").asText(templateName));
        payload.put("language_code", languageCode);
        payload.put("variables", variables);
        payload.put("async_dispatch", true);

        JsonNode response = client.transport().send(
                ApiRequest.of(HttpMethod.POST, "whatsapp/messages/send/")
                        .json(payload)
                        .allowRetry(false),
                JsonNode.class);
        System.out.println("Send response: " + response.toPrettyString());
    }

    private static JsonNode findTemplate(NovaClient client, String templateName) {
        int page = 1;
        JsonNode fallback = null;
        while (true) {
            JsonNode res = client.transport().send(
                    ApiRequest.of(HttpMethod.GET, "whatsapp/templates/")
                            .query(Query.builder().search(templateName).page(page).pageSize(50).build()),
                    JsonNode.class);
            JsonNode results = res.path("results");
            if (!results.isArray() || results.isEmpty()) {
                break;
            }
            for (JsonNode tpl : results) {
                if (templateName.equalsIgnoreCase(tpl.path("name").asText())) {
                    if ("APPROVED".equalsIgnoreCase(tpl.path("status").asText())) {
                        return tpl;
                    }
                    if (fallback == null) {
                        fallback = tpl;
                    }
                }
            }
            if (res.path("pagination").path("next").isNull()
                    || res.path("pagination").path("next").isMissingNode()) {
                break;
            }
            page++;
        }
        return fallback;
    }

    private static String resolveIntegrationId(NovaClient client, JsonNode template) {
        String tplIntegration = template.path("integration").asText("");
        if (!tplIntegration.isBlank() && !"null".equals(tplIntegration)) {
            return tplIntegration;
        }
        JsonNode integrations = client.transport().send(
                ApiRequest.of(HttpMethod.GET, "whatsapp/integrations/"),
                JsonNode.class);
        JsonNode results = integrations.path("results");
        if (!results.isArray() || results.isEmpty()) {
            throw new IllegalStateException("No WhatsApp integrations found for this tenant.");
        }
        return results.get(0).path("id").asText();
    }

    private static String resolveContactId(NovaClient client, String phoneQuery) {
        for (Contact contact : client.contacts().list(Query.builder().search(phoneQuery).pageSize(10).build())) {
            if (contact.id() != null && !contact.id().isBlank()) {
                return contact.id();
            }
        }
        return phoneQuery.startsWith("+") ? phoneQuery : "+91" + phoneQuery;
    }

    private static Map<String, String> collectTenants(UserMe me, Login login) {
        Map<String, String> tenants = new LinkedHashMap<>();
        String envTenant = System.getenv("NOVA_TENANT_ID");
        if (envTenant != null && !envTenant.isBlank()) {
            tenants.put(envTenant.trim(), "NOVA_TENANT_ID");
            return tenants;
        }
        if (me.currentTenant() != null && me.currentTenant().id() != null) {
            String name = me.currentTenant().name() != null ? me.currentTenant().name() : "Current Tenant";
            tenants.put(me.currentTenant().id(), name);
        }
        if (login.tenants() != null) {
            for (TenantMembershipSummary t : login.tenants()) {
                if (t.id() != null) {
                    tenants.putIfAbsent(t.id(), t.name() != null ? t.name() : t.id());
                }
            }
        }
        return tenants;
    }

    private static String envOrDefault(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? fallback : value.trim();
    }

    private static String argOrEnv(String[] args, int idx, String envName) {
        if (args != null && args.length > idx && args[idx] != null && !args[idx].isBlank()) {
            return args[idx].trim();
        }
        String value = System.getenv(envName);
        if (value != null && !value.isBlank()) {
            return value.trim();
        }
        throw new IllegalStateException("Missing required input: pass arg[" + idx + "] or set " + envName);
    }
}
