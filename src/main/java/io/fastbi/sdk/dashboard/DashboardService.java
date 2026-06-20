package io.fastbi.sdk.dashboard;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.List;

/**
 * Manages global dashboard templates, organization dashboards, and widgets.
 */
public class DashboardService {

    private final HttpExecutor executor;

    public DashboardService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Templates ────────────────────────────────────────────────────────────

    public DashboardTemplate createTemplate(CreateDashboardTemplateRequest request) {
        return executor.post("/dashboards/templates", request, new TypeReference<>() {});
    }

    public DashboardTemplate getTemplate(String name) {
        return executor.get("/dashboards/templates/" + name, new TypeReference<>() {});
    }

    public List<DashboardTemplate> listTemplates(DashboardListFilter filter) {
        return executor.get("/dashboards/templates" + paginationParams(filter), new TypeReference<>() {});
    }

    public DashboardTemplate updateTemplate(String name, UpdateDashboardTemplateRequest request) {
        return executor.put("/dashboards/templates/" + name, request, new TypeReference<>() {});
    }

    public void deleteTemplate(String name) {
        executor.delete("/dashboards/templates/" + name);
    }

    // ── Dashboards ──────────────────────────────────────────────────────────

    public Dashboard create(CreateDashboardRequest request) {
        return executor.post("/dashboards", request, new TypeReference<>() {});
    }

    public Dashboard get(String slug) {
        return executor.get("/dashboards/" + slug, new TypeReference<>() {});
    }

    public List<Dashboard> list(String organizationName, DashboardListFilter filter) {
        String params = "?organization_name=" + encode(organizationName) + paginationParams(filter).replace("?", "&");
        return executor.get("/dashboards" + params, new TypeReference<>() {});
    }

    public Dashboard update(String slug, UpdateDashboardRequest request) {
        return executor.put("/dashboards/" + slug, request, new TypeReference<>() {});
    }

    public void delete(String slug) {
        executor.delete("/dashboards/" + slug);
    }

    // ── Widgets ─────────────────────────────────────────────────────────────

    public Widget addWidget(String dashboardSlug, AddWidgetRequest request) {
        return executor.post("/dashboards/" + dashboardSlug + "/widgets", request, new TypeReference<>() {});
    }

    public List<Widget> listWidgets(String dashboardSlug) {
        return executor.get("/dashboards/" + dashboardSlug + "/widgets", new TypeReference<>() {});
    }

    public Widget updateWidget(String dashboardSlug, String widgetTitle, UpdateWidgetRequest request) {
        return executor.put("/dashboards/" + dashboardSlug + "/widgets/" + encode(widgetTitle), request, new TypeReference<>() {});
    }

    public void deleteWidget(String dashboardSlug, String widgetTitle) {
        executor.delete("/dashboards/" + dashboardSlug + "/widgets/" + encode(widgetTitle));
    }

    private String paginationParams(DashboardListFilter f) {
        if (f == null) return "";
        StringBuilder sb = new StringBuilder("?");
        if (f.getLimit() > 0) sb.append("limit=").append(f.getLimit()).append("&");
        if (f.getOffset() > 0) sb.append("offset=").append(f.getOffset()).append("&");
        String result = sb.toString();
        return result.equals("?") ? "" : result.replaceAll("[?&]$", "");
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
