package io.fastbi.sdk.dashboard;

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
class DashboardServiceTest {

    @Mock HttpExecutor executor;
    private DashboardService service;

    @BeforeEach
    void setUp() {
        service = new DashboardService(executor);
    }

    @Test
    void createTemplate_postsToTemplatesEndpoint() {
        DashboardTemplate tmpl = new DashboardTemplate();
        tmpl.setId("tmpl-1");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(tmpl);

        DashboardTemplate result = service.createTemplate(
                CreateDashboardTemplateRequest.builder().name("Executive Overview").build());

        assertThat(result.getId()).isEqualTo("tmpl-1");
        verify(executor).post(eq("/dashboards/templates"), any(), any());
    }

    @Test
    void getTemplate_getsFromNamePath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new DashboardTemplate());

        service.getTemplate("Executive Overview");

        verify(executor).get(eq("/dashboards/templates/Executive Overview"), any());
    }

    @Test
    void listTemplates_withPagination_appendsParams() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listTemplates(DashboardListFilter.builder().limit(10).offset(5).build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("limit=10");
        assertThat(path.getValue()).contains("offset=5");
    }

    @Test
    void deleteTemplate_deletesCorrectPath() {
        service.deleteTemplate("my-template");
        verify(executor).delete("/dashboards/templates/my-template");
    }

    @Test
    void create_postsToRootDashboardEndpoint() {
        Dashboard dash = new Dashboard();
        dash.setSlug("q4-exec");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(dash);

        Dashboard result = service.create(CreateDashboardRequest.builder()
                .name("Q4 Executive")
                .organizationName("Acme Corp")
                .build());

        assertThat(result.getSlug()).isEqualTo("q4-exec");
        verify(executor).post(eq("/dashboards"), any(), any());
    }

    @Test
    void get_getsFromSlugPath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new Dashboard());

        service.get("q4-exec");

        verify(executor).get(eq("/dashboards/q4-exec"), any());
    }

    @Test
    void delete_deletesSlugPath() {
        service.delete("q4-exec");
        verify(executor).delete("/dashboards/q4-exec");
    }

    @Test
    void addWidget_postsToWidgetsSubpath() {
        Widget w = new Widget();
        w.setId("w-1");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(w);

        Widget result = service.addWidget("q4-exec", AddWidgetRequest.builder()
                .title("Revenue Trend")
                .type("line_chart")
                .build());

        assertThat(result.getId()).isEqualTo("w-1");
        verify(executor).post(eq("/dashboards/q4-exec/widgets"), any(), any());
    }

    @Test
    void deleteWidget_deletesFromWidgetsSubpath() {
        service.deleteWidget("q4-exec", "Revenue Trend");
        verify(executor).delete(eq("/dashboards/q4-exec/widgets/Revenue+Trend"));
    }

    @Test
    void listWidgets_getsFromWidgetsSubpath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listWidgets("q4-exec");

        verify(executor).get(eq("/dashboards/q4-exec/widgets"), any());
    }
}
