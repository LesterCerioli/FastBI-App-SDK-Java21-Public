package io.fastbi.sdk.ai;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * AI-powered analytical insights covering customers, financials, KPIs, products,
 * intelligence aggregation, workflows, tasks, automotive, feedback, and report runs.
 * <p>
 * All methods use statistical analysis and RAG — no external LLM calls.
 */
public class AiService {

    private final HttpExecutor executor;

    public AiService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Customers ────────────────────────────────────────────────────────────

    public Map<String, Object> compareTiers() { return get("/ai/customers/tiers"); }
    public Map<String, Object> identifyAtRiskCustomers() { return get("/ai/customers/at-risk"); }
    public Map<String, Object> getCustomerSegments() { return get("/ai/customers/segments"); }
    public Map<String, Object> getChurnSignals() { return get("/ai/customers/churn-signals"); }

    // ── Financials ───────────────────────────────────────────────────────────

    public Map<String, Object> getCogsBreakdown() { return get("/ai/financial/cogs-breakdown"); }

    public Map<String, Object> compareMarginByDimension(String dimension) {
        return get("/ai/financial/margin-by-dimension?dimension=" + dimension);
    }

    public Map<String, Object> getMarginLeaks() { return get("/ai/financial/margin-leaks"); }
    public Map<String, Object> getChannelProfitability() { return get("/ai/financial/channel-profitability"); }

    public Map<String, Object> comparePeriodMargins(String startDate, String endDate) {
        return get("/ai/financial/period-comparison?start_date=" + startDate + "&end_date=" + endDate);
    }

    // ── KPIs ─────────────────────────────────────────────────────────────────

    public Map<String, Object> getKpiDeviations() { return get("/ai/kpis/deviations"); }
    public Map<String, Object> getSustainedDeviations() { return get("/ai/kpis/sustained-deviations"); }
    public Map<String, Object> getKpiTrends() { return get("/ai/kpis/trends"); }
    public Map<String, Object> correlateKpis() { return get("/ai/kpis/correlations"); }

    // ── Products ─────────────────────────────────────────────────────────────

    public Map<String, Object> getBcgMatrix() { return get("/ai/products/bcg-matrix"); }
    public Map<String, Object> compareMarginVsTarget() { return get("/ai/products/margin-vs-target"); }
    public Map<String, Object> getProductLifecycle() { return get("/ai/products/lifecycle"); }
    public Map<String, Object> getUnderperformingProducts() { return get("/ai/products/underperforming"); }

    // ── Intelligence ─────────────────────────────────────────────────────────

    public Map<String, Object> getTopPatterns() { return get("/ai/intelligence/top-patterns"); }
    public Map<String, Object> getInsightEffectiveness() { return get("/ai/intelligence/insight-effectiveness"); }
    public Map<String, Object> getAnomalySeverityDistribution() { return get("/ai/intelligence/anomaly-severity"); }
    public Map<String, Object> getLearningConfidenceDistribution() { return get("/ai/intelligence/learning-confidence"); }
    public Map<String, Object> getOrganizationHealthScore() { return get("/ai/intelligence/health-score"); }
    public Map<String, Object> getActiveInsightSummary() { return get("/ai/intelligence/active-insights"); }

    // ── Workflows ────────────────────────────────────────────────────────────

    public Map<String, Object> getAccountingWorkflowStatus() { return get("/ai/workflows/accounting/status"); }
    public Map<String, Object> getBlockedWorkflows() { return get("/ai/workflows/accounting/blocked"); }
    public Map<String, Object> compareAccountingCompletionByYear() { return get("/ai/workflows/accounting/completion-by-year"); }
    public Map<String, Object> getSalesWorkflowStatus() { return get("/ai/workflows/sales/status"); }

    // ── Tasks ────────────────────────────────────────────────────────────────

    public Map<String, Object> getTaskThroughput() { return get("/ai/tasks/throughput"); }
    public Map<String, Object> getTaskBacklog() { return get("/ai/tasks/backlog"); }
    public Map<String, Object> getTaskFailurePatterns() { return get("/ai/tasks/failure-patterns"); }
    public Map<String, Object> getTaskDurationBenchmarks() { return get("/ai/tasks/duration-benchmarks"); }

    // ── Automotive ───────────────────────────────────────────────────────────

    public Map<String, Object> getFleetUtilization() { return get("/ai/automotive/fleet-utilization"); }
    public Map<String, Object> getOverdueRentals() { return get("/ai/automotive/overdue-rentals"); }
    public Map<String, Object> getRentalDurationPatterns() { return get("/ai/automotive/rental-duration"); }
    public Map<String, Object> compareAutomotiveStatusCompletion() { return get("/ai/automotive/status-comparison"); }

    // ── Feedback ─────────────────────────────────────────────────────────────

    public Map<String, Object> getFeedbackSentiment() { return get("/ai/feedback/sentiment"); }
    public Map<String, Object> getInsightActionRate() { return get("/ai/feedback/insight-action-rate"); }
    public Map<String, Object> getAnalysisResultPatterns() { return get("/ai/feedback/analysis-patterns"); }
    public Map<String, Object> getDatasetProfileSummary() { return get("/ai/feedback/dataset-profile"); }

    // ── Report Runs ──────────────────────────────────────────────────────────

    public Map<String, Object> getRunStatusDistribution() { return get("/ai/report-runs/status-distribution"); }
    public Map<String, Object> getStageBottlenecks() { return get("/ai/report-runs/stage-bottlenecks"); }
    public Map<String, Object> getReportRunFailureRate() { return get("/ai/report-runs/failure-rate"); }
    public Map<String, Object> getDeliveryTimeTrend() { return get("/ai/report-runs/delivery-trend"); }

    private Map<String, Object> get(String path) {
        return executor.get(path, new TypeReference<>() {});
    }
}
