package io.fastbi.sdk.revenue;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class RevenueServiceTest {

    @Mock HttpExecutor executor;
    private RevenueService service;

    @BeforeEach
    void setUp() {
        service = new RevenueService(executor);
    }

    @Test
    void executiveReport_getsFromCorrectEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("summary", "ok"));

        service.executiveReport();

        verify(executor).get(eq("/reports/revenue/executive"), any());
    }

    @Test
    void regionalReport_includesRegionInPath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.regionalReport("southeast");

        verify(executor).get(eq("/reports/revenue/regional/southeast"), any());
    }

    @Test
    void businessUnitReport_includesBuInPath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.businessUnitReport("retail");

        verify(executor).get(eq("/reports/revenue/business-unit/retail"), any());
    }

    @Test
    void calculate_postsToCalculateEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.calculate(CalculateRevenueRequest.builder()
                .organizationName("Acme Corp")
                .startDate("2025-01-01")
                .endDate("2025-12-31")
                .breakdown("monthly")
                .build());

        verify(executor).post(eq("/reports/revenue/calculate"), any(), any());
    }

    @Test
    void timeSeries_includesOrgAndDatesInPath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.timeSeries("Acme Corp", "2025-01-01", "2025-12-31");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/reports/revenue/time-series");
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).contains("start_date=2025-01-01");
        assertThat(path.getValue()).contains("end_date=2025-12-31");
    }
}
