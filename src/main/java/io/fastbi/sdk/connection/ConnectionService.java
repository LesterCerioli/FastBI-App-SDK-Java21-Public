package io.fastbi.sdk.connection;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.List;
import java.util.Map;

/**
 * Manages database connections, query execution, schema discovery, saved queries, and cache.
 */
public class ConnectionService {

    private final HttpExecutor executor;

    public ConnectionService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> register(RegisterConnectionRequest request) {
        return executor.post("/connections", request, new TypeReference<>() {});
    }

    public List<Map<String, Object>> list(String organizationName) {
        return executor.get("/connections?organization_name=" + encode(organizationName), new TypeReference<>() {});
    }

    public void delete(String connectionName) {
        executor.delete("/connections/" + connectionName);
    }

    public Map<String, Object> test(String connectionName) {
        return executor.post("/connections/" + connectionName + "/test", null, new TypeReference<>() {});
    }

    public Map<String, Object> executeQuery(String connectionName, ExecuteQueryRequest request) {
        return executor.post("/connections/" + connectionName + "/query", request, new TypeReference<>() {});
    }

    public Map<String, Object> validateQuery(String connectionName, ExecuteQueryRequest request) {
        return executor.post("/connections/" + connectionName + "/query/validate", request, new TypeReference<>() {});
    }

    public Map<String, Object> estimateRowCount(String connectionName, ExecuteQueryRequest request) {
        return executor.post("/connections/" + connectionName + "/query/estimate", request, new TypeReference<>() {});
    }

    public Map<String, Object> executeBatch(BatchExecuteRequest request) {
        return executor.post("/connections/query/batch", request, new TypeReference<>() {});
    }

    public List<Map<String, Object>> listTables(String connectionName) {
        return executor.get("/connections/" + connectionName + "/tables", new TypeReference<>() {});
    }

    public Map<String, Object> getTableSchema(String connectionName, String tableName) {
        return executor.get("/connections/" + connectionName + "/tables/" + tableName + "/schema", new TypeReference<>() {});
    }

    public Map<String, Object> getConnectionStats() {
        return executor.get("/connections/stats", new TypeReference<>() {});
    }

    public Map<String, Object> getCacheStats() {
        return executor.get("/connections/cache/stats", new TypeReference<>() {});
    }

    public void clearCache() {
        executor.delete("/connections/cache");
    }

    public Map<String, Object> saveQuery(SaveQueryRequest request) {
        return executor.post("/connections/saved-queries", request, new TypeReference<>() {});
    }

    public List<Map<String, Object>> getSavedQueries(String organizationName) {
        return executor.get("/connections/saved-queries?organization_name=" + encode(organizationName), new TypeReference<>() {});
    }

    public Map<String, Object> updateSavedQuery(String name, UpdateSavedQueryRequest request) {
        return executor.put("/connections/saved-queries/" + name, request, new TypeReference<>() {});
    }

    public void deleteSavedQuery(String name) {
        executor.delete("/connections/saved-queries/" + name);
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
