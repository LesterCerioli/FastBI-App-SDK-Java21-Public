package io.fastbi.sdk.report;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
class ReportServiceTest {

    @Mock HttpExecutor executor;
    private ReportService service;

    @BeforeEach
    void setUp() {
        service = new ReportService(executor);
    }

    @Test
    void createRun_postsToRunsEndpoint() {
        ReportRun run = new ReportRun();
        run.setId("run-1");
        run.setStage("draft");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(run);

        ReportRun result = service.createRun(CreateRunRequest.builder()
                .templateName("monthly-financial")
                .organizationName("Acme Corp")
                .build());

        assertThat(result.getId()).isEqualTo("run-1");
        verify(executor).post(eq("/reports/runs"), any(), any());
    }

    @Test
    void listRuns_includesOrgAndPagination() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listRuns("Acme Corp", 20, 0);

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/reports/runs");
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).contains("limit=20");
        assertThat(path.getValue()).contains("offset=0");
    }

    @Test
    void transitionRun_postsToTransitionSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(new ReportRun());

        service.transitionRun("2025-01-01T00:00:00Z",
                TransitionRunRequest.builder().targetStage("in_review").build());

        verify(executor).post(eq("/reports/runs/2025-01-01T00:00:00Z/transition"), any(), any());
    }

    @Test
    void approveReview_postsToApproveSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("status", "approved"));

        service.approveReview("run-1", ApproveReviewRequest.builder().approvedBy("cfo@acme.com").build());

        verify(executor).post(eq("/reports/runs/run-1/review/approve"), any(), any());
    }

    @Test
    void rejectReview_postsToRejectSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.rejectReview("run-1", RejectReviewRequest.builder()
                .rejectedBy("auditor@acme.com")
                .reason("Numbers don't match")
                .build());

        verify(executor).post(eq("/reports/runs/run-1/review/reject"), any(), any());
    }

    @Test
    void overrideSection_putsToSectionSubpath() {
        when(executor.put(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.overrideSection("run-1", "section-abc",
                OverrideSectionRequest.builder().updatedBy("editor@acme.com").build());

        verify(executor).put(eq("/reports/runs/run-1/sections/section-abc/override"), any(), any());
    }

    @Test
    void createSchedule_postsToSchedulesEndpoint() {
        ReportSchedule schedule = new ReportSchedule();
        schedule.setName("monthly-close");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(schedule);

        ReportSchedule result = service.createSchedule(CreateScheduleRequest.builder()
                .name("monthly-close")
                .templateName("monthly-financial")
                .cronExpr("0 6 1 * *")
                .build());

        assertThat(result.getName()).isEqualTo("monthly-close");
        verify(executor).post(eq("/reports/schedules"), any(), any());
    }

    @Test
    void listSchedules_getsFromSchedulesEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listSchedules();

        verify(executor).get(eq("/reports/schedules"), any());
    }

    @Test
    void deleteSchedule_deletesFromSchedulesPath() {
        service.deleteSchedule("monthly-close");
        verify(executor).delete("/reports/schedules/monthly-close");
    }

    @Test
    void triggerSchedule_postsToTriggerSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.triggerSchedule("monthly-close");

        verify(executor).post(eq("/reports/schedules/monthly-close/trigger"), any(), any());
    }

    @Test
    void generateNarrative_postsToNarrativeEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("text", "narrative"));

        service.generateNarrative(GenerateNarrativeRequest.builder()
                .runId("run-1")
                .organizationName("Acme Corp")
                .language("en")
                .build());

        verify(executor).post(eq("/reports/narratives/generate"), any(), any());
    }

    @Test
    void forceReindex_postsToReindexEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.forceReindex();

        verify(executor).post(eq("/reports/knowledge-base/reindex"), any(), any());
    }

    @Test
    void retrieveContext_includesQueryAndLimit() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.retrieveContext("revenue growth", 10);

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/reports/knowledge-base");
        assertThat(path.getValue()).contains("query=");
        assertThat(path.getValue()).contains("limit=10");
    }
}
