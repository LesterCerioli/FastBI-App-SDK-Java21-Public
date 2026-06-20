package io.fastbi.sdk.kpi;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages KPI lifecycle: create, read, update, delete, list, and history.
 */
public class KpiService {

    private final HttpExecutor executor;

    public KpiService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Kpi create(CreateKpiRequest request) {
        return executor.post("/kpis", request, new TypeReference<>() {});
    }

    public Kpi get(String code, String organizationName) {
        String path = "/kpis/" + code + "?organization_name=" + encode(organizationName);
        return executor.get(path, new TypeReference<>() {});
    }

    public Kpi update(String code, UpdateKpiRequest request) {
        return executor.put("/kpis/" + code, request, new TypeReference<>() {});
    }

    public void delete(String code, String organizationName) {
        executor.delete("/kpis/" + code + "?organization_name=" + encode(organizationName));
    }

    public KpiListResponse list(String organizationName, KpiListFilter filter) {
        StringBuilder path = new StringBuilder("/kpis?organization_name=").append(encode(organizationName));
        if (filter != null) {
            if (filter.getCategory() != null) path.append("&category=").append(encode(filter.getCategory()));
            if (filter.getStatus() != null) path.append("&status=").append(encode(filter.getStatus()));
            if (filter.getCode() != null) path.append("&code=").append(encode(filter.getCode()));
            if (filter.getName() != null) path.append("&name=").append(encode(filter.getName()));
            if (filter.getReportingPeriod() != null) path.append("&reporting_period=").append(encode(filter.getReportingPeriod()));
            if (filter.getApplicableRegion() != null) path.append("&applicable_region=").append(encode(filter.getApplicableRegion()));
            if (filter.getAlertEnabled() != null) path.append("&alert_enabled=").append(filter.getAlertEnabled());
            if (filter.getLimit() > 0) path.append("&limit=").append(filter.getLimit());
            if (filter.getOffset() > 0) path.append("&offset=").append(filter.getOffset());
            if (filter.getOrderBy() != null) path.append("&order_by=").append(encode(filter.getOrderBy()));
            if (filter.getOrderDir() != null) path.append("&order_dir=").append(encode(filter.getOrderDir()));
        }
        return executor.get(path.toString(), new TypeReference<>() {});
    }

    public KpiHistoryResponse history(String code, String organizationName, int limit, int offset) {
        String path = "/kpis/" + code + "/history?organization_name=" + encode(organizationName)
                + "&limit=" + limit + "&offset=" + offset;
        return executor.get(path, new TypeReference<>() {});
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
