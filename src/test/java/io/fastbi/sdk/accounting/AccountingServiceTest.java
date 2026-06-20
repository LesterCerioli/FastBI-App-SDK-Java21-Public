package io.fastbi.sdk.accounting;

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
class AccountingServiceTest {

    @Mock HttpExecutor executor;
    private AccountingService service;

    @BeforeEach
    void setUp() {
        service = new AccountingService(executor);
    }

    // ── Templates ─────────────────────────────────────────────────────────────

    @Test
    void createTemplate_postsToTemplatesEndpoint() {
        AccountingTemplate tmpl = new AccountingTemplate();
        tmpl.setName("monthly-close");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(tmpl);

        AccountingTemplate result = service.createTemplate(
                CreateAccountingTemplateRequest.builder()
                        .name("monthly-close")
                        .category("close")
                        .build());

        assertThat(result.getName()).isEqualTo("monthly-close");
        verify(executor).post(eq("/accounting/templates"), any(), any());
    }

    @Test
    void getAllTemplates_getsFromTemplatesEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.getAllTemplates();

        verify(executor).get(eq("/accounting/templates"), any());
    }

    @Test
    void getTemplatesByCategory_appendsCategoryAsPathSegment() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.getTemplatesByCategory("close");

        verify(executor).get(eq("/accounting/templates/category/close"), any());
    }

    @Test
    void getTemplatesByTaxRegime_appendsRegimeAsPathSegment() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.getTemplatesByTaxRegime("US-GAAP");

        verify(executor).get(eq("/accounting/templates/tax-regime/US-GAAP"), any());
    }

    @Test
    void updateTemplate_putsToTemplateName() {
        when(executor.put(anyString(), any(), any(TypeReference.class))).thenReturn(new AccountingTemplate());

        service.updateTemplate("monthly-close",
                UpdateAccountingTemplateRequest.builder()
                        .category("period-end")
                        .build());

        verify(executor).put(eq("/accounting/templates/monthly-close"), any(), any());
    }

    // ── Workflows ─────────────────────────────────────────────────────────────

    @Test
    void createWorkflowFromTemplate_postsToWorkflowsEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("id", "wf-1"));

        service.createWorkflowFromTemplate(
                CreateWorkflowFromTemplateRequest.builder()
                        .templateName("monthly-close")
                        .fiscalYear(2025)
                        .build());

        verify(executor).post(eq("/accounting/workflows"), any(), any());
    }

    @Test
    void getWorkflowsByFiscalPeriod_appendsFiscalYearAsPathSegment() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.getWorkflowsByFiscalPeriod("2025");

        verify(executor).get(eq("/accounting/workflows/2025"), any());
    }

    // ── Compliance ────────────────────────────────────────────────────────────

    @Test
    void getComplianceCalendar_appendsFiscalYearAsPathSegment() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getComplianceCalendar("2025");

        verify(executor).get(eq("/accounting/compliance-calendar/2025"), any());
    }
}
