package io.fastbi.sdk.ai;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class AiServiceTest {

    @Mock HttpExecutor executor;
    private AiService service;

    @BeforeEach
    void setUp() {
        service = new AiService(executor);
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());
    }

    
    @Test
    void compareTiers_getsFromTiersEndpoint() {
        service.compareTiers();
        verify(executor).get(eq("/ai/customers/tiers"), any());
    }

    @Test
    void identifyAtRiskCustomers_getsFromAtRiskEndpoint() {
        service.identifyAtRiskCustomers();
        verify(executor).get(eq("/ai/customers/at-risk"), any());
    }

    @Test
    void getCustomerSegments_getsFromSegmentsEndpoint() {
        service.getCustomerSegments();
        verify(executor).get(eq("/ai/customers/segments"), any());
    }

    @Test
    void getChurnSignals_getsFromChurnSignalsEndpoint() {
        service.getChurnSignals();
        verify(executor).get(eq("/ai/customers/churn-signals"), any());
    }

    
    @Test
    void getCogsBreakdown_getsFromCogsEndpoint() {
        service.getCogsBreakdown();
        verify(executor).get(eq("/ai/financial/cogs-breakdown"), any());
    }

    @Test
    void getMarginLeaks_getsFromMarginLeaksEndpoint() {
        service.getMarginLeaks();
        verify(executor).get(eq("/ai/financial/margin-leaks"), any());
    }

    @Test
    void getChannelProfitability_getsFromChannelProfitabilityEndpoint() {
        service.getChannelProfitability();
        verify(executor).get(eq("/ai/financial/channel-profitability"), any());
    }

    @Test
    void compareMarginByDimension_appendsDimensionAsQueryParam() {
        service.compareMarginByDimension("region");
        verify(executor).get(eq("/ai/financial/margin-by-dimension?dimension=region"), any());
    }

    @Test
    void comparePeriodMargins_appendsDatesAsQueryParams() {
        service.comparePeriodMargins("2025-01-01", "2025-12-31");
        verify(executor).get(
                eq("/ai/financial/period-comparison?start_date=2025-01-01&end_date=2025-12-31"), any());
    }

    
    @Test
    void getKpiDeviations_getsFromDeviationsEndpoint() {
        service.getKpiDeviations();
        verify(executor).get(eq("/ai/kpis/deviations"), any());
    }

    @Test
    void getKpiTrends_getsFromTrendsEndpoint() {
        service.getKpiTrends();
        verify(executor).get(eq("/ai/kpis/trends"), any());
    }

    @Test
    void correlateKpis_getsFromCorrelationsEndpoint() {
        service.correlateKpis();
        verify(executor).get(eq("/ai/kpis/correlations"), any());
    }

    
    @Test
    void getBcgMatrix_getsFromBcgMatrixEndpoint() {
        service.getBcgMatrix();
        verify(executor).get(eq("/ai/products/bcg-matrix"), any());
    }

    @Test
    void getUnderperformingProducts_getsFromUnderperformingEndpoint() {
        service.getUnderperformingProducts();
        verify(executor).get(eq("/ai/products/underperforming"), any());
    }

    
    @Test
    void getOrganizationHealthScore_getsFromHealthScoreEndpoint() {
        service.getOrganizationHealthScore();
        verify(executor).get(eq("/ai/intelligence/health-score"), any());
    }

    @Test
    void getActiveInsightSummary_getsFromActiveInsightsEndpoint() {
        service.getActiveInsightSummary();
        verify(executor).get(eq("/ai/intelligence/active-insights"), any());
    }

    
    @Test
    void getRunStatusDistribution_getsFromStatusDistributionEndpoint() {
        service.getRunStatusDistribution();
        verify(executor).get(eq("/ai/report-runs/status-distribution"), any());
    }

    @Test
    void getStageBottlenecks_getsFromStageBottlenecksEndpoint() {
        service.getStageBottlenecks();
        verify(executor).get(eq("/ai/report-runs/stage-bottlenecks"), any());
    }
}
