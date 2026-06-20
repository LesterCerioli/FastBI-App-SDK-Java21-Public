package io.fastbi.sdk.sales;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Natural language Q&amp;A, semantic retrieval, trend prediction, and AI-generated insights for sales.
 */
public class SalesService {

    private final HttpExecutor executor;

    public SalesService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> ask(AskQuestionRequest request) {
        return executor.post("/sales/ask", request, new TypeReference<>() {});
    }

    public Map<String, Object> retrieveContext(RetrieveSalesContextRequest request) {
        return executor.post("/sales/context", request, new TypeReference<>() {});
    }

    public Map<String, Object> discoverTables() {
        return executor.get("/sales/tables", new TypeReference<>() {});
    }

    public Map<String, Object> predictTrend(PredictSalesTrendRequest request) {
        return executor.post("/sales/predict", request, new TypeReference<>() {});
    }

    public Map<String, Object> generateInsights() {
        return executor.get("/sales/insights", new TypeReference<>() {});
    }

    public Map<String, Object> health() {
        return executor.get("/sales/health", new TypeReference<>() {});
    }
}
