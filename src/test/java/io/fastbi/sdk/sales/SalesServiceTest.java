package io.fastbi.sdk.sales;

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
class SalesServiceTest {

    @Mock HttpExecutor executor;
    private SalesService service;

    @BeforeEach
    void setUp() {
        service = new SalesService(executor);
    }

    @Test
    void ask_postsToAskEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("answer", "42"));

        service.ask(AskQuestionRequest.builder()
                .question("What is our top product by margin?")
                .organizationName("Acme Corp")
                .build());

        verify(executor).post(eq("/sales/ask"), any(), any());
    }

    @Test
    void retrieveContext_postsToContextEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.retrieveContext(RetrieveSalesContextRequest.builder()
                .query("top products by region")
                .organizationName("Acme Corp")
                .build());

        verify(executor).post(eq("/sales/context"), any(), any());
    }

    @Test
    void discoverTables_getsFromTablesEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.discoverTables();

        verify(executor).get(eq("/sales/tables"), any());
    }

    @Test
    void predictTrend_postsToPredictEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.predictTrend(PredictSalesTrendRequest.builder()
                .organizationName("Acme Corp")
                .monthsAhead(3)
                .productCategory("electronics")
                .build());

        verify(executor).post(eq("/sales/predict"), any(), any());
    }

    @Test
    void generateInsights_getsFromInsightsEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.generateInsights();

        verify(executor).get(eq("/sales/insights"), any());
    }

    @Test
    void health_getsFromHealthEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("status", "ok"));

        service.health();

        verify(executor).get(eq("/sales/health"), any());
    }
}
