package io.fastbi.sdk.analytics;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Revenue analytics, forecasting, and product mix optimization.
 */
public class AnalyticsService {

    private final HttpExecutor executor;

    public AnalyticsService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> revenueInsights(RevenueInsightsFilter filter) {
        StringBuilder path = new StringBuilder("/analytics/revenue-insights?");
        if (filter != null) {
            if (filter.getStartDate() != null) path.append("start_date=").append(filter.getStartDate()).append("&");
            if (filter.getEndDate() != null) path.append("end_date=").append(filter.getEndDate()).append("&");
            if (filter.getCategory() != null) path.append("category=").append(filter.getCategory()).append("&");
            if (filter.getRegion() != null) path.append("region=").append(filter.getRegion()).append("&");
        }
        return executor.get(path.toString().replaceAll("[?&]$", ""), new TypeReference<>() {});
    }

    public Map<String, Object> expansionOpportunities(ExpansionOpportunitiesRequest request) {
        return executor.get("/analytics/expansion-opportunities", new TypeReference<>() {});
    }

    public Map<String, Object> optimizeProductMix(ProductMixRequest request) {
        return executor.post("/analytics/product-mix", request, new TypeReference<>() {});
    }

    public Map<String, Object> forecastRevenue(ForecastRequest request) {
        return executor.post("/analytics/forecast", request, new TypeReference<>() {});
    }
}
