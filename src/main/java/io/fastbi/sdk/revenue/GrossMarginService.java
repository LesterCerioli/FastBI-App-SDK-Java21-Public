package io.fastbi.sdk.revenue;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Gross margin reports sliced by product, customer tier, region, channel, and forecast.
 */
public class GrossMarginService {

    private final HttpExecutor executor;

    public GrossMarginService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> overall() {
        return executor.get("/reports/gross-margin", new TypeReference<>() {});
    }

    public Map<String, Object> byProduct() {
        return executor.get("/reports/gross-margin/by-product", new TypeReference<>() {});
    }

    public Map<String, Object> byCustomerTier() {
        return executor.get("/reports/gross-margin/by-customer-tier", new TypeReference<>() {});
    }

    public Map<String, Object> byRegion() {
        return executor.get("/reports/gross-margin/by-region", new TypeReference<>() {});
    }

    public Map<String, Object> byChannel() {
        return executor.get("/reports/gross-margin/by-channel", new TypeReference<>() {});
    }

    public Map<String, Object> forecast() {
        return executor.get("/reports/gross-margin/forecast", new TypeReference<>() {});
    }
}
