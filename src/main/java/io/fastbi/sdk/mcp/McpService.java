package io.fastbi.sdk.mcp;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * MCP (Multi-Component Pipeline) orchestration: analytics pipelines, insight detection,
 * narrative generation, query routing, and goal execution.
 */
public class McpService {

    private final HttpExecutor executor;

    public McpService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Analytics ────────────────────────────────────────────────────────────

    public Map<String, Object> analyzeKpis(McpAnalyticsRequest request) {
        return post("/mcp/analytics/kpis", request);
    }

    public Map<String, Object> analyzeRevenue(McpAnalyticsRequest request) {
        return post("/mcp/analytics/revenue", request);
    }

    public Map<String, Object> analyzeSales(McpAnalyticsRequest request) {
        return post("/mcp/analytics/sales", request);
    }

    public Map<String, Object> analyzeProducts(McpAnalyticsRequest request) {
        return post("/mcp/analytics/products", request);
    }

    public Map<String, Object> fullAnalysis(McpAnalyticsRequest request) {
        return post("/mcp/analytics/full", request);
    }

    // ── Insights ─────────────────────────────────────────────────────────────

    public Map<String, Object> detectAnomalies(McpInsightRequest request) {
        return post("/mcp/insights/anomalies", request);
    }

    public Map<String, Object> diagnoseDecline(McpInsightRequest request) {
        return post("/mcp/insights/decline", request);
    }

    public Map<String, Object> generateNarrative(McpNarrativeRequest request) {
        return post("/mcp/insights/narrative", request);
    }

    // ── Orchestrate ──────────────────────────────────────────────────────────

    public Map<String, Object> routeQuery(McpRouteQueryRequest request) {
        return post("/mcp/orchestrate/route", request);
    }

    public Map<String, Object> executeGoal(McpExecuteGoalRequest request) {
        return post("/mcp/orchestrate/execute", request);
    }

    public Map<String, Object> rebuildSkillIndex() {
        return post("/mcp/orchestrate/rebuild", null);
    }

    private Map<String, Object> post(String path, Object body) {
        return executor.post(path, body, new TypeReference<>() {});
    }
}
