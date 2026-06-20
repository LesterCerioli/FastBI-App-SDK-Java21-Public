import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;

import java.util.Map;

/**
 * Demonstrates AI analytical endpoints across customers, financials, KPIs, products,
 * intelligence, automotive, and feedback domains.
 */
public class AiIntelligenceExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        System.out.println("=== Customer Intelligence ===");
        print("At-risk customers", client.ai().identifyAtRiskCustomers());
        print("Customer segments", client.ai().getCustomerSegments());
        print("Churn signals",     client.ai().getChurnSignals());

        System.out.println("=== Financial Analysis ===");
        print("COGS breakdown",     client.ai().getCogsBreakdown());
        print("Margin leaks",       client.ai().getMarginLeaks());
        print("Channel profitability", client.ai().getChannelProfitability());

        System.out.println("=== KPI Intelligence ===");
        print("KPI deviations",  client.ai().getKpiDeviations());
        print("KPI correlations",client.ai().correlateKpis());

        System.out.println("=== Product Portfolio ===");
        print("BCG matrix",              client.ai().getBcgMatrix());
        print("Underperforming products", client.ai().getUnderperformingProducts());

        System.out.println("=== Organization Health ===");
        print("Health score",        client.ai().getOrganizationHealthScore());
        print("Active insights",     client.ai().getActiveInsightSummary());

        System.out.println("=== Automotive ===");
        print("Fleet utilization",   client.ai().getFleetUtilization());
        print("Overdue rentals",     client.ai().getOverdueRentals());
    }

    private static void print(String label, Map<String, Object> result) {
        System.out.printf("  %-30s → keys: %s%n", label, result.keySet());
    }
}
