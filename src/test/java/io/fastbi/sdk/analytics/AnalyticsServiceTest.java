package io.fastbi.sdk.analytics;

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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class AnalyticsServiceTest {

    @Mock HttpExecutor executor;
    private AnalyticsService service;

    @BeforeEach
    void setUp() {
        service = new AnalyticsService(executor);
    }

    @Test
    void revenueInsights_withAllFilters_buildsQueryString() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("data", "ok"));

        service.revenueInsights(RevenueInsightsFilter.builder()
                .startDate("2025-01-01")
                .endDate("2025-12-31")
                .region("southeast")
                .category("electronics")
                .build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("start_date=2025-01-01");
        assertThat(path.getValue()).contains("end_date=2025-12-31");
        assertThat(path.getValue()).contains("region=southeast");
        assertThat(path.getValue()).contains("category=electronics");
    }

    @Test
    void revenueInsights_withNullFilter_callsBaseEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.revenueInsights(null);

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/analytics/revenue-insights");
        assertThat(path.getValue()).doesNotContain("start_date");
    }

    @Test
    void forecastRevenue_postsRequest() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("forecast", "data"));

        service.forecastRevenue(ForecastRequest.builder()
                .organizationName("Acme Corp")
                .monthsAhead(6)
                .includeExternalFactors(true)
                .build());

        verify(executor).post(anyString(), any(ForecastRequest.class), any());
    }

    @Test
    void forecastRevenue_postsToCorrectEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.forecastRevenue(ForecastRequest.builder().organizationName("Acme").monthsAhead(3).build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).post(path.capture(), any(), any());
        assertThat(path.getValue()).isEqualTo("/analytics/forecast");
    }

    @Test
    void optimizeProductMix_postsToCorrectEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.optimizeProductMix(ProductMixRequest.builder().organizationName("Acme Corp").build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).post(path.capture(), any(), any());
        assertThat(path.getValue()).isEqualTo("/analytics/product-mix");
    }
}
