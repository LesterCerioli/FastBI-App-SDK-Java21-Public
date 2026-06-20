package io.fastbi.sdk.mcp;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class McpServiceTest {

    @Mock HttpExecutor executor;
    private McpService service;

    @BeforeEach
    void setUp() {
        service = new McpService(executor);
    }

    
    @Test
    void analyzeKpis_postsToAnalyticsKpisEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.analyzeKpis(McpAnalyticsRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/analytics/kpis"), any(), any());
    }

    @Test
    void analyzeRevenue_postsToAnalyticsRevenueEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.analyzeRevenue(McpAnalyticsRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/analytics/revenue"), any(), any());
    }

    @Test
    void analyzeSales_postsToAnalyticsSalesEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.analyzeSales(McpAnalyticsRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/analytics/sales"), any(), any());
    }

    @Test
    void analyzeProducts_postsToAnalyticsProductsEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.analyzeProducts(McpAnalyticsRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/analytics/products"), any(), any());
    }

    @Test
    void fullAnalysis_postsToAnalyticsFullEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.fullAnalysis(McpAnalyticsRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/analytics/full"), any(), any());
    }

    
    @Test
    void detectAnomalies_postsToInsightsAnomaliesEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.detectAnomalies(McpInsightRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/insights/anomalies"), any(), any());
    }

    @Test
    void diagnoseDecline_postsToInsightsDeclineEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.diagnoseDecline(McpInsightRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/insights/decline"), any(), any());
    }

    @Test
    void generateNarrative_postsToInsightsNarrativeEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.generateNarrative(McpNarrativeRequest.builder().organizationName("Acme Corp").build());

        verify(executor).post(eq("/mcp/insights/narrative"), any(), any());
    }

        @Test
    void routeQuery_postsToOrchestrateRouteEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("route", "analytics"));

        service.routeQuery(McpRouteQueryRequest.builder()
                .query("What is our revenue trend?")
                .topK(5)
                .build());

        verify(executor).post(eq("/mcp/orchestrate/route"), any(), any());
    }

    @Test
    void executeGoal_postsToOrchestrateExecuteEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("status", "completed"));

        service.executeGoal(McpExecuteGoalRequest.builder()
                .goal("Increase gross margin by 5%")
                .organizationName("Acme Corp")
                .build());

        verify(executor).post(eq("/mcp/orchestrate/execute"), any(), any());
    }

    @Test
    void rebuildSkillIndex_postsToOrchestrateRebuildEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("indexed", 42));

        service.rebuildSkillIndex();

        verify(executor).post(eq("/mcp/orchestrate/rebuild"), any(), any());
    }
}
