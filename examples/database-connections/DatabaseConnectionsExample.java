import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.connection.*;

import java.util.List;
import java.util.Map;

/**
 * Demonstrates database connection registration, query execution, schema discovery,
 * batch queries, and saved query management.
 */
public class DatabaseConnectionsExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        String org = "Acme Corp";

        // Register connection
        client.connections().register(RegisterConnectionRequest.builder()
                .organizationName(org)
                .connectionName("prod-db")
                .host("db.example.com")
                .port(5432)
                .databaseName("analytics")
                .username("reader")
                .password("s3cr3t")
                .dbType(DbType.POSTGRES)
                .sslMode("require")
                .build());
        System.out.println("Connection registered.");

        // Test connection
        Map<String, Object> testResult = client.connections().test("prod-db");
        System.out.println("Test: " + testResult);

        // Execute a query
        Map<String, Object> rows = client.connections().executeQuery("prod-db",
                ExecuteQueryRequest.builder()
                        .organizationName(org)
                        .query("SELECT product, SUM(revenue) AS total FROM sales GROUP BY product LIMIT 10")
                        .useCache(true)
                        .cacheTtlSeconds(300)
                        .build());
        System.out.println("Query result: " + rows);

        // Discover schema
        List<Map<String, Object>> tables = client.connections().listTables("prod-db");
        System.out.printf("Tables: %d%n", tables.size());

        // Save a query for reuse
        client.connections().saveQuery(SaveQueryRequest.builder()
                .organizationName(org)
                .name("top-products")
                .connectionName("prod-db")
                .query("SELECT product, SUM(revenue) AS total FROM sales GROUP BY product ORDER BY total DESC LIMIT 5")
                .description("Top 5 products by revenue")
                .build());
        System.out.println("Query saved.");

        // Fetch saved queries
        List<Map<String, Object>> saved = client.connections().getSavedQueries(org);
        System.out.printf("Saved queries: %d%n", saved.size());

        // Delete connection
        client.connections().delete("prod-db");
        System.out.println("Connection deleted.");
    }
}
