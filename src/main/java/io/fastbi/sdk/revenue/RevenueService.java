package io.fastbi.sdk.revenue;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Pre-built revenue reports: executive, regional, business-unit, time-series, and calculated.
 */
public class RevenueService {

    private final HttpExecutor executor;

    public RevenueService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> executiveReport() {
        return executor.get("/reports/revenue/executive", new TypeReference<>() {});
    }

    public Map<String, Object> regionalReport(String region) {
        return executor.get("/reports/revenue/regional/" + region, new TypeReference<>() {});
    }

    public Map<String, Object> businessUnitReport(String businessUnit) {
        return executor.get("/reports/revenue/business-unit/" + businessUnit, new TypeReference<>() {});
    }

    public Map<String, Object> calculate(CalculateRevenueRequest request) {
        return executor.post("/reports/revenue/calculate", request, new TypeReference<>() {});
    }

    public Map<String, Object> timeSeries(String organizationName, String startDate, String endDate) {
        String path = "/reports/revenue/time-series?organization_name=" + encode(organizationName)
                + "&start_date=" + startDate + "&end_date=" + endDate;
        return executor.get(path, new TypeReference<>() {});
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
