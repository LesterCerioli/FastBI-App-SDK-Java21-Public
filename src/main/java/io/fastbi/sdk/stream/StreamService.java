package io.fastbi.sdk.stream;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Real-time Server-Sent Event streams and streaming pipeline management.
 * <p>
 * All {@code stream*()} methods return a lazy {@link Stream}{@code <}{@link SseEvent}{@code >}
 * that must be <strong>closed</strong> after use (try-with-resources) to release the underlying
 * HTTP connection.
 *
 * <pre>{@code
 * try (Stream<SseEvent> events = client.stream().kpis()) {
 *     events.limit(100).forEach(e -> System.out.println(e.data()));
 * }
 * }</pre>
 */
public class StreamService {

    private final HttpExecutor executor;

    public StreamService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Event feeds ──────────────────────────────────────────────────────────

    public Stream<SseEvent> events() {
        return executor.stream("GET", "/stream/events", null);
    }

    public Stream<SseEvent> health() {
        return executor.stream("GET", "/stream/health", null);
    }

    // ── KPI streams ──────────────────────────────────────────────────────────

    public Stream<SseEvent> kpis() {
        return executor.stream("GET", "/stream/kpis", null);
    }

    public Stream<SseEvent> kpiByCode(String code) {
        return executor.stream("GET", "/stream/kpis/" + code, null);
    }

    // ── Anomalies ────────────────────────────────────────────────────────────

    public Stream<SseEvent> anomalies() {
        return executor.stream("GET", "/stream/anomalies", null);
    }

    public Stream<SseEvent> anomaliesByOrg(String organizationName) {
        return executor.stream("GET", "/stream/anomalies/" + encode(organizationName), null);
    }

    public Map<String, Object> triggerAnomalyScan() {
        return executor.post("/stream/anomalies/trigger", null, new TypeReference<>() {});
    }

    // ── Pipelines ────────────────────────────────────────────────────────────

    public Map<String, Object> createPipeline(CreatePipelineRequest request) {
        return executor.post("/stream/pipelines", request, new TypeReference<>() {});
    }

    public List<Map<String, Object>> listPipelines() {
        return executor.get("/stream/pipelines", new TypeReference<>() {});
    }

    public Stream<SseEvent> streamPipeline(String name) {
        return executor.stream("GET", "/stream/pipelines/" + name, null);
    }

    public Map<String, Object> getPipelineResult(String name) {
        return executor.get("/stream/pipelines/" + name + "/result", new TypeReference<>() {});
    }

    public void stopPipeline(String name) {
        executor.delete("/stream/pipelines/" + name);
    }

    // ── Metrics ──────────────────────────────────────────────────────────────

    public Stream<SseEvent> metrics() {
        return executor.stream("GET", "/stream/metrics", null);
    }

    public Map<String, Object> metricsSnapshot() {
        return executor.get("/stream/metrics/snapshot", new TypeReference<>() {});
    }

    // ── Report streams ───────────────────────────────────────────────────────

    public Stream<SseEvent> generateReport(GenerateReportStreamRequest request) {
        return executor.stream("POST", "/stream/reports/generate", request);
    }

    public Stream<SseEvent> streamReport(String jobName) {
        return executor.stream("GET", "/stream/reports/" + jobName, null);
    }

    public Map<String, Object> getReportStatus(String jobName) {
        return executor.get("/stream/reports/" + jobName + "/status", new TypeReference<>() {});
    }

    public Stream<SseEvent> streamRunState(String createdAt) {
        return executor.stream("GET", "/stream/reports/runs/" + createdAt, null);
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
