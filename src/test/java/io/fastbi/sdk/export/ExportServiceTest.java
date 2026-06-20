package io.fastbi.sdk.export;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class ExportServiceTest {

    @Mock HttpExecutor executor;
    private ExportService service;

    private static final String BASE_URL = "http://localhost:3050/api/v1";

    @BeforeEach
    void setUp() {
        service = new ExportService(executor, BASE_URL);
    }

    // ── Excel ────────────────────────────────────────────────────────────────

    @Test
    void exportExcel_postsToExcelArtifactEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("status", "queued"));

        service.exportExcel("run-1", ExcelExportRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/reports/runs/run-1/artifacts/excel"), any(), any());
    }

    @Test
    void getExcelArtifactInfo_getsFromExcelEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getExcelArtifactInfo("run-1");

        verify(executor).get(eq("/reports/runs/run-1/artifacts/excel"), any());
    }

    @Test
    void downloadExcelUrl_returnsFullUrl() {
        String url = service.downloadExcelUrl("run-1");

        assertThat(url).isEqualTo(BASE_URL + "/reports/runs/run-1/artifacts/excel/download");
    }

    
    @Test
    void exportCsv_postsToCorrectEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.exportCsv("2025-01-01", CsvExportRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/reports/runs/2025-01-01/artifacts/csv"), any(), any());
    }

    @Test
    void downloadCsvUrl_returnsFullUrl() {
        String url = service.downloadCsvUrl("2025-01-01");

        assertThat(url).isEqualTo(BASE_URL + "/reports/runs/2025-01-01/artifacts/csv/download");
    }

    @Test
    void upsertCsvProfile_postsToProfileEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.upsertCsvProfile("monthly-financial", UpsertCsvProfileRequest.builder()
                .fields(List.of(CsvFieldMapping.builder().sourceField("revenue").columnName("Revenue").order(1).build()))
                .build());

        verify(executor).post(eq("/reports/templates/monthly-financial/csv-profile"), any(), any());
    }

    @Test
    void getCsvProfile_getsFromProfileEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getCsvProfile("monthly-financial");

        verify(executor).get(eq("/reports/templates/monthly-financial/csv-profile"), any());
    }

    
    @Test
    void renderPdf_postsToCorrectEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.renderPdf("run-1", PdfRenderRequest.builder()
                .organizationName("Acme Corp")
                .brandName("acme-brand")
                .build());

        verify(executor).post(eq("/reports/runs/run-1/artifacts/pdf"), any(), any());
    }

    @Test
    void downloadPdfUrl_returnsFullUrl() {
        String url = service.downloadPdfUrl("run-1");

        assertThat(url).isEqualTo(BASE_URL + "/reports/runs/run-1/artifacts/pdf/download");
    }

    @Test
    void getPdfArtifactInfo_getsFromPdfEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getPdfArtifactInfo("run-1");

        verify(executor).get(eq("/reports/runs/run-1/artifacts/pdf"), any());
    }
}
