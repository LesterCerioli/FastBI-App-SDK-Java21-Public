package io.fastbi.sdk.report;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.List;
import java.util.Map;

/**
 * Manages report runs, their lifecycle transitions, review workflows, schedules,
 * narrative generation, and the report knowledge base.
 */
public class ReportService {

    private final HttpExecutor executor;

    public ReportService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Runs ─────────────────────────────────────────────────────────────────

    public ReportRun createRun(CreateRunRequest request) {
        return executor.post("/reports/runs", request, new TypeReference<>() {});
    }

    public List<ReportRun> listRuns(String organizationName, int limit, int offset) {
        String path = "/reports/runs?organization_name=" + encode(organizationName)
                + "&limit=" + limit + "&offset=" + offset;
        return executor.get(path, new TypeReference<>() {});
    }

    public ReportRun transitionRun(String createdAt, TransitionRunRequest request) {
        return executor.post("/reports/runs/" + createdAt + "/transition", request, new TypeReference<>() {});
    }

    public ReportRun approveRun(String createdAt, ApproveReviewRequest request) {
        return executor.post("/reports/runs/" + createdAt + "/approve", request, new TypeReference<>() {});
    }

    public List<ReportRun> getRunsByStage(String stageStartedAt) {
        return executor.get("/reports/runs/" + stageStartedAt, new TypeReference<>() {});
    }

    public Map<String, Object> getReviewDetails(String runId) {
        return executor.get("/reports/runs/" + runId + "/review", new TypeReference<>() {});
    }

    public Map<String, Object> approveReview(String runId, ApproveReviewRequest request) {
        return executor.post("/reports/runs/" + runId + "/review/approve", request, new TypeReference<>() {});
    }

    public Map<String, Object> rejectReview(String runId, RejectReviewRequest request) {
        return executor.post("/reports/runs/" + runId + "/review/reject", request, new TypeReference<>() {});
    }

    public Map<String, Object> overrideSection(String runId, String sectionId, OverrideSectionRequest request) {
        return executor.put("/reports/runs/" + runId + "/sections/" + sectionId + "/override", request, new TypeReference<>() {});
    }

    // ── Jobs ─────────────────────────────────────────────────────────────────

    public List<Map<String, Object>> listJobs() {
        return executor.get("/reports/jobs", new TypeReference<>() {});
    }

    public Map<String, Object> getJob(String id) {
        return executor.get("/reports/jobs/" + id, new TypeReference<>() {});
    }

    public Map<String, Object> getQueueMetrics() {
        return executor.get("/reports/jobs/metrics", new TypeReference<>() {});
    }

    public Map<String, Object> retryJob(String id) {
        return executor.post("/reports/jobs/" + id + "/retry", null, new TypeReference<>() {});
    }

    // ── Schedules ────────────────────────────────────────────────────────────

    public ReportSchedule createSchedule(CreateScheduleRequest request) {
        return executor.post("/reports/schedules", request, new TypeReference<>() {});
    }

    public List<ReportSchedule> listSchedules() {
        return executor.get("/reports/schedules", new TypeReference<>() {});
    }

    public ReportSchedule getSchedule(String name) {
        return executor.get("/reports/schedules/" + name, new TypeReference<>() {});
    }

    public ReportSchedule updateSchedule(String name, UpdateScheduleRequest request) {
        return executor.put("/reports/schedules/" + name, request, new TypeReference<>() {});
    }

    public void deleteSchedule(String name) {
        executor.delete("/reports/schedules/" + name);
    }

    public Map<String, Object> triggerSchedule(String name) {
        return executor.post("/reports/schedules/" + name + "/trigger", null, new TypeReference<>() {});
    }

    // ── Narratives ───────────────────────────────────────────────────────────

    public Map<String, Object> generateNarrative(GenerateNarrativeRequest request) {
        return executor.post("/reports/narratives/generate", request, new TypeReference<>() {});
    }

    public Map<String, Object> getNarrativeSections(String runId) {
        return executor.get("/reports/narratives/" + runId, new TypeReference<>() {});
    }

    // ── Knowledge base ───────────────────────────────────────────────────────

    public List<Map<String, Object>> listKnowledgeSources() {
        return executor.get("/reports/knowledge-base/sources", new TypeReference<>() {});
    }

    public Map<String, Object> retrieveContext(String query, int limit) {
        String path = "/reports/knowledge-base?query=" + encode(query) + "&limit=" + limit;
        return executor.get(path, new TypeReference<>() {});
    }

    public Map<String, Object> forceReindex() {
        return executor.post("/reports/knowledge-base/reindex", null, new TypeReference<>() {});
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
