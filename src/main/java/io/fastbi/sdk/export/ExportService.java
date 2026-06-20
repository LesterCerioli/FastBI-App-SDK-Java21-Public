package io.fastbi.sdk.export;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Exports report runs to Excel, CSV, and PDF formats.
 */
public class ExportService {

    private final HttpExecutor executor;
    private final String baseUrl;

    public ExportService(HttpExecutor executor, String baseUrl) {
        this.executor = executor;
        this.baseUrl = baseUrl;
    }

    // ── Excel ────────────────────────────────────────────────────────────────

    public Map<String, Object> exportExcel(String runId, ExcelExportRequest request) {
        return executor.post("/reports/runs/" + runId + "/artifacts/excel", request, new TypeReference<>() {});
    }

    public Map<String, Object> getExcelArtifactInfo(String runId) {
        return executor.get("/reports/runs/" + runId + "/artifacts/excel", new TypeReference<>() {});
    }

    /** Returns the download URL for an Excel artifact. Add a Bearer token to the request header. */
    public String downloadExcelUrl(String runId) {
        return baseUrl + "/reports/runs/" + runId + "/artifacts/excel/download";
    }

    // ── CSV ──────────────────────────────────────────────────────────────────

    public Map<String, Object> exportCsv(String createdAt, CsvExportRequest request) {
        return executor.post("/reports/runs/" + createdAt + "/artifacts/csv", request, new TypeReference<>() {});
    }

    public Map<String, Object> getCsvArtifactInfo(String createdAt) {
        return executor.get("/reports/runs/" + createdAt + "/artifacts/csv", new TypeReference<>() {});
    }

    /** Returns the download URL for a CSV artifact. Add a Bearer token to the request header. */
    public String downloadCsvUrl(String createdAt) {
        return baseUrl + "/reports/runs/" + createdAt + "/artifacts/csv/download";
    }

    public Map<String, Object> upsertCsvProfile(String templateName, UpsertCsvProfileRequest request) {
        return executor.post("/reports/templates/" + templateName + "/csv-profile", request, new TypeReference<>() {});
    }

    public Map<String, Object> getCsvProfile(String templateName) {
        return executor.get("/reports/templates/" + templateName + "/csv-profile", new TypeReference<>() {});
    }

    // ── PDF ──────────────────────────────────────────────────────────────────

    public Map<String, Object> renderPdf(String runId, PdfRenderRequest request) {
        return executor.post("/reports/runs/" + runId + "/artifacts/pdf", request, new TypeReference<>() {});
    }

    public Map<String, Object> getPdfArtifactInfo(String runId) {
        return executor.get("/reports/runs/" + runId + "/artifacts/pdf", new TypeReference<>() {});
    }

    /** Returns the download URL for a PDF artifact. Add a Bearer token to the request header. */
    public String downloadPdfUrl(String runId) {
        return baseUrl + "/reports/runs/" + runId + "/artifacts/pdf/download";
    }
}
