package io.fastbi.sdk.kpi;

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
class KpiServiceTest {

    @Mock HttpExecutor executor;

    private KpiService service;

    @BeforeEach
    void setUp() {
        service = new KpiService(executor);
    }

    @Test
    void create_postsToKpisEndpoint() {
        Kpi expected = kpi("NET_MARGIN");
        when(executor.post(eq("/kpis"), any(), any(TypeReference.class))).thenReturn(expected);

        Kpi result = service.create(CreateKpiRequest.builder()
                .code("NET_MARGIN")
                .name("Net Profit Margin")
                .organizationName("Acme Corp")
                .build());

        assertThat(result.getCode()).isEqualTo("NET_MARGIN");
        verify(executor).post(eq("/kpis"), any(), any());
    }

    @Test
    void get_buildsPathWithCodeAndOrgParam() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(kpi("NET_MARGIN"));

        service.get("NET_MARGIN", "Acme Corp");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/kpis/NET_MARGIN");
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).contains("Acme+Corp");
    }

    @Test
    void update_putsToKpiCodeEndpoint() {
        Kpi updated = kpi("NET_MARGIN");
        updated.setCurrentValue(20.0);
        when(executor.put(anyString(), any(), any(TypeReference.class))).thenReturn(updated);

        Kpi result = service.update("NET_MARGIN", UpdateKpiRequest.builder()
                .organizationName("Acme Corp")
                .currentValue(20.0)
                .build());

        assertThat(result.getCurrentValue()).isEqualTo(20.0);
        verify(executor).put(eq("/kpis/NET_MARGIN"), any(), any());
    }

    @Test
    void delete_deletesWithOrgNameParam() {
        service.delete("NET_MARGIN", "Acme Corp");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).delete(path.capture());
        assertThat(path.getValue()).contains("/kpis/NET_MARGIN");
        assertThat(path.getValue()).contains("organization_name");
    }

    @Test
    void list_includesOrganizationAndFilterParams() {
        KpiListResponse listResp = new KpiListResponse();
        listResp.setData(List.of(kpi("NET_MARGIN")));
        listResp.setTotal(1);
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(listResp);

        service.list("Acme Corp", KpiListFilter.builder()
                .category("financial")
                .limit(20)
                .orderBy("created_at")
                .orderDir("DESC")
                .build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).contains("category=financial");
        assertThat(path.getValue()).contains("limit=20");
        assertThat(path.getValue()).contains("order_by=created_at");
        assertThat(path.getValue()).contains("order_dir=DESC");
    }

    @Test
    void list_withNullFilter_onlyIncludesOrg() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new KpiListResponse());

        service.list("Acme Corp", null);

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).doesNotContain("limit");
    }

    @Test
    void history_buildsPathWithCodeAndPagination() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new KpiHistoryResponse());

        service.history("NET_MARGIN", "Acme Corp", 50, 10);

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/kpis/NET_MARGIN/history");
        assertThat(path.getValue()).contains("limit=50");
        assertThat(path.getValue()).contains("offset=10");
    }

    private Kpi kpi(String code) {
        Kpi k = new Kpi();
        k.setCode(code);
        k.setName("Test KPI");
        k.setOrganizationName("Acme Corp");
        return k;
    }
}
