import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.kpi.*;

/**
 * Demonstrates full KPI lifecycle: create → read → update → list → history → delete.
 *
 * Run with:
 *   export FASTBI_BASE_URL=http://localhost:3050/api/v1
 *   export FASTBI_CLIENT_ID=your_client
 *   export FASTBI_SECRET=your_secret
 */
public class KpiLifecycleExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        String org = "Acme Corp";

        // Create
        Kpi kpi = client.kpis().create(CreateKpiRequest.builder()
                .code("NET_MARGIN")
                .name("Net Profit Margin")
                .organizationName(org)
                .category("financial")
                .currentValue(18.5)
                .targetValue(22.0)
                .unit("%")
                .reportingPeriod("quarterly")
                .alertEnabled(true)
                .alertThreshold(15.0)
                .build());
        System.out.printf("Created  KPI: %s (id=%s)%n", kpi.getCode(), kpi.getId());

        // Read
        Kpi fetched = client.kpis().get("NET_MARGIN", org);
        System.out.printf("Fetched  KPI: %.2f / %.2f %s%n",
                fetched.getCurrentValue(), fetched.getTargetValue(), fetched.getUnit());

        // Update
        Kpi updated = client.kpis().update("NET_MARGIN", UpdateKpiRequest.builder()
                .organizationName(org)
                .currentValue(19.1)
                .build());
        System.out.printf("Updated  KPI: currentValue=%.2f%n", updated.getCurrentValue());

        // List with filters
        KpiListResponse list = client.kpis().list(org, KpiListFilter.builder()
                .category("financial")
                .limit(20)
                .orderBy("created_at")
                .orderDir("DESC")
                .build());
        System.out.printf("Listed   KPIs: %d total%n", list.getTotal());

        // History
        KpiHistoryResponse history = client.kpis().history("NET_MARGIN", org, 10, 0);
        System.out.printf("History  entries: %d%n", history.getTotal());

        // Delete
        client.kpis().delete("NET_MARGIN", org);
        System.out.println("Deleted  KPI: NET_MARGIN");
    }
}
