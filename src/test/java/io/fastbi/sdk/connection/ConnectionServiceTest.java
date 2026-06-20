package io.fastbi.sdk.connection;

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
class ConnectionServiceTest {

    @Mock HttpExecutor executor;
    private ConnectionService service;

    @BeforeEach
    void setUp() {
        service = new ConnectionService(executor);
    }

    @Test
    void register_postsToConnectionsEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("id", "c-1"));

        service.register(RegisterConnectionRequest.builder()
                .organizationName("Acme Corp")
                .connectionName("prod-db")
                .host("db.example.com")
                .port(5432)
                .databaseName("analytics")
                .username("reader")
                .password("secret")
                .dbType(DbType.POSTGRES)
                .build());

        verify(executor).post(eq("/connections"), any(), any());
    }

    @Test
    void list_includesOrgNameParam() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.list("Acme Corp");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/connections");
        assertThat(path.getValue()).contains("organization_name");
    }

    @Test
    void delete_deletesConnectionNamePath() {
        service.delete("prod-db");
        verify(executor).delete("/connections/prod-db");
    }

    @Test
    void test_postsToTestSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("status", "ok"));

        service.test("prod-db");

        verify(executor).post(eq("/connections/prod-db/test"), any(), any());
    }

    @Test
    void executeQuery_postsToQuerySubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("rows", 10));

        service.executeQuery("prod-db", ExecuteQueryRequest.builder()
                .organizationName("Acme Corp")
                .query("SELECT 1")
                .build());

        verify(executor).post(eq("/connections/prod-db/query"), any(), any());
    }

    @Test
    void validateQuery_postsToValidateSubpath() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("valid", true));

        service.validateQuery("prod-db", ExecuteQueryRequest.builder()
                .organizationName("Acme Corp")
                .query("SELECT 1")
                .build());

        verify(executor).post(eq("/connections/prod-db/query/validate"), any(), any());
    }

    @Test
    void executeBatch_postsToBatchEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of());

        service.executeBatch(BatchExecuteRequest.builder()
                .organizationName("Acme Corp")
                .queries(List.of())
                .build());

        verify(executor).post(eq("/connections/query/batch"), any(), any());
    }

    @Test
    void listTables_getsFromTablesSubpath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(List.of());

        service.listTables("prod-db");

        verify(executor).get(eq("/connections/prod-db/tables"), any());
    }

    @Test
    void getTableSchema_getsFromSchemaSubpath() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getTableSchema("prod-db", "sales");

        verify(executor).get(eq("/connections/prod-db/tables/sales/schema"), any());
    }

    @Test
    void clearCache_deletesFromCacheEndpoint() {
        service.clearCache();
        verify(executor).delete("/connections/cache");
    }

    @Test
    void getCacheStats_getsFromCacheStatsEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());

        service.getCacheStats();

        verify(executor).get(eq("/connections/cache/stats"), any());
    }

    @Test
    void saveQuery_postsToSavedQueriesEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("id", "q-1"));

        service.saveQuery(SaveQueryRequest.builder()
                .organizationName("Acme Corp")
                .name("top-products")
                .connectionName("prod-db")
                .query("SELECT 1")
                .build());

        verify(executor).post(eq("/connections/saved-queries"), any(), any());
    }

    @Test
    void deleteSavedQuery_deletesFromSavedQueriesPath() {
        service.deleteSavedQuery("top-products");
        verify(executor).delete("/connections/saved-queries/top-products");
    }
}
