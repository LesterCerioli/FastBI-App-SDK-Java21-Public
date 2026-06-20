import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.mcp.*;

import java.util.Map;

/**
 * Demonstrates MCP orchestration: full analysis, anomaly detection, query routing, and goal execution.
 */
public class McpAnalyticsExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        String org = "Acme Corp";

        // Full analysis across all dimensions
        Map<String, Object> analysis = client.mcp().fullAnalysis(McpAnalyticsRequest.builder()
                .organizationName(org)
                .startDate("2025-01-01")
                .endDate("2025-12-31")
                .maxSkills(6)
                .build());
        System.out.println("Full analysis: " + analysis.keySet());

        // Route a natural language query to the best skill
        Map<String, Object> route = client.mcp().routeQuery(McpRouteQueryRequest.builder()
                .query("which KPIs are below target this quarter?")
                .topK(5)
                .build());
        System.out.println("Route result: " + route);

        // Detect anomalies
        Map<String, Object> anomalies = client.mcp().detectAnomalies(McpInsightRequest.builder()
                .organizationName(org)
                .startDate("2025-01-01")
                .endDate("2025-12-31")
                .build());
        System.out.println("Anomalies: " + anomalies);

        // Generate narrative
        Map<String, Object> narrative = client.mcp().generateNarrative(McpNarrativeRequest.builder()
                .organizationName(org)
                .language("en")
                .build());
        System.out.println("Narrative: " + narrative);

        // Execute a high-level goal
        Map<String, Object> goal = client.mcp().executeGoal(McpExecuteGoalRequest.builder()
                .organizationName(org)
                .goal("analyze_kpis")
                .startDate("2025-01-01")
                .endDate("2025-12-31")
                .build());
        System.out.println("Goal result: " + goal);
    }
}
