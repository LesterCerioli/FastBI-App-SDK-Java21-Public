package io.fastbi.sdk.stream;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class StreamServiceTest {

    @Mock HttpExecutor executor;
    private StreamService service;

    @BeforeEach
    void setUp() {
        service = new StreamService(executor);
    }

    @Test
    void kpis_streamsFromKpisPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.kpis();

        verify(executor).stream(eq("GET"), eq("/stream/kpis"), isNull());
    }

    @Test
    void kpiByCode_appendsCodeToPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.kpiByCode("NET_MARGIN");

        verify(executor).stream(eq("GET"), eq("/stream/kpis/NET_MARGIN"), isNull());
    }

    @Test
    void events_streamsFromEventsPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.events();

        verify(executor).stream(eq("GET"), eq("/stream/events"), isNull());
    }

    @Test
    void anomalies_streamsFromAnomaliesPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.anomalies();

        verify(executor).stream(eq("GET"), eq("/stream/anomalies"), isNull());
    }

    @Test
    void anomaliesByOrg_encodesOrgNameInPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.anomaliesByOrg("Acme Corp");

        verify(executor).stream(eq("GET"), eq("/stream/anomalies/Acme+Corp"), isNull());
    }

    @Test
    void triggerAnomalyScan_postsToTriggerEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.triggerAnomalyScan();

        verify(executor).post(eq("/stream/anomalies/trigger"), isNull(), any());
    }

    @Test
    void createPipeline_postsToCorrectEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("id", "pipe-1"));

        service.createPipeline(CreatePipelineRequest.builder()
                .name("kpi-live-feed")
                .organizationName("Acme Corp")
                .build());

        verify(executor).post(eq("/stream/pipelines"), any(), any());
    }

    @Test
    void listPipelines_getsFromPipelinesEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listPipelines();

        verify(executor).get(eq("/stream/pipelines"), any());
    }

    @Test
    void stopPipeline_deletesFromPipelinesPath() {
        service.stopPipeline("pipe-1");
        verify(executor).delete("/stream/pipelines/pipe-1");
    }

    @Test
    void streamPipeline_streamsFromPipelineNamePath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.streamPipeline("kpi-live-feed");

        verify(executor).stream(eq("GET"), eq("/stream/pipelines/kpi-live-feed"), isNull());
    }

    @Test
    void metricsSnapshot_getsFromSnapshotEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("active_connections", 3));

        service.metricsSnapshot();

        verify(executor).get(eq("/stream/metrics/snapshot"), any());
    }

    @Test
    void metrics_streamsFromMetricsPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.metrics();

        verify(executor).stream(eq("GET"), eq("/stream/metrics"), isNull());
    }

    @Test
    void streamReport_appendsJobNameToPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.streamReport("run-2025-01");

        verify(executor).stream(eq("GET"), eq("/stream/reports/run-2025-01"), isNull());
    }

    @Test
    void generateReport_postsStreamToGenerateEndpoint() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.generateReport(GenerateReportStreamRequest.builder()
                .organizationName("Acme Corp")
                .templateName("monthly-financial")
                .build());

        verify(executor).stream(eq("POST"), eq("/stream/reports/generate"), any(GenerateReportStreamRequest.class));
    }

    @Test
    void streamRunState_appendsCreatedAtToPath() {
        when(executor.stream(anyString(), anyString(), any())).thenReturn(Stream.empty());

        service.streamRunState("2025-01-01T00:00:00Z");

        verify(executor).stream(eq("GET"), eq("/stream/reports/runs/2025-01-01T00:00:00Z"), isNull());
    }
}
