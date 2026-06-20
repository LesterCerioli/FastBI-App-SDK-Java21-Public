package io.fastbi.sdk;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.accounting.AccountingService;
import io.fastbi.sdk.ai.AiService;
import io.fastbi.sdk.analytics.AnalyticsService;
import io.fastbi.sdk.auth.AuthService;
import io.fastbi.sdk.auth.TokenResponse;
import io.fastbi.sdk.connection.ConnectionService;
import io.fastbi.sdk.dashboard.DashboardService;
import io.fastbi.sdk.export.ExportService;
import io.fastbi.sdk.http.HttpExecutor;
import io.fastbi.sdk.http.TokenManager;
import io.fastbi.sdk.kpi.KpiService;
import io.fastbi.sdk.mcp.McpService;
import io.fastbi.sdk.ml.MlService;
import io.fastbi.sdk.organization.OrganizationService;
import io.fastbi.sdk.report.ReportService;
import io.fastbi.sdk.revenue.GrossMarginService;
import io.fastbi.sdk.revenue.RevenueService;
import io.fastbi.sdk.sales.SalesService;
import io.fastbi.sdk.stream.StreamService;

import java.util.Map;

/**
 * Main entry point for the FastBI Java SDK.
 * <p>
 * Tokens are obtained automatically before the first authenticated request
 * and refreshed 30 seconds before expiry. Create a single instance per
 * application and share it across threads — it is fully thread-safe.
 *
 * <pre>{@code
 * FastBiClient client = FastBiClient.create(
 *     FastBiConfig.builder()
 *         .baseUrl("https://your-fastbi-instance.com/api/v1")
 *         .clientId("your-client-id")
 *         .secret("your-secret")
 *         .build()
 * );
 *
 * Kpi kpi = client.kpis().get("REVENUE_GROWTH", "Acme Corp");
 * }</pre>
 */
public final class FastBiClient {

    private final AuthService auth;
    private final AccountingService accounting;
    private final AiService ai;
    private final AnalyticsService analytics;
    private final ConnectionService connections;
    private final DashboardService dashboards;
    private final ExportService exports;
    private final GrossMarginService grossMargin;
    private final KpiService kpis;
    private final McpService mcp;
    private final MlService ml;
    private final OrganizationService organizations;
    private final ReportService reports;
    private final RevenueService revenue;
    private final SalesService sales;
    private final StreamService stream;

    private FastBiClient(FastBiConfig config) {
        TokenManager tokenManager = new TokenManager();

        // Public executor (no auth) used only for token generation.
        HttpExecutor publicExecutor = new HttpExecutor(
                config.getHttpClient(),
                config.getBaseUrl(),
                new TokenManager(),
                null);

        TokenManager.TokenSupplier supplier = () -> {
            Map<String, String> body = Map.of("client_id", config.getClientId(), "secret", config.getSecret());
            return publicExecutor.postPublic("/auth/token", body, new TypeReference<TokenResponse>() {});
        };

        HttpExecutor executor = new HttpExecutor(
                config.getHttpClient(),
                config.getBaseUrl(),
                tokenManager,
                supplier);

        this.auth = new AuthService(executor);
        this.accounting = new AccountingService(executor);
        this.ai = new AiService(executor);
        this.analytics = new AnalyticsService(executor);
        this.connections = new ConnectionService(executor);
        this.dashboards = new DashboardService(executor);
        this.exports = new ExportService(executor, config.getBaseUrl());
        this.grossMargin = new GrossMarginService(executor);
        this.kpis = new KpiService(executor);
        this.mcp = new McpService(executor);
        this.ml = new MlService(executor);
        this.organizations = new OrganizationService(executor);
        this.reports = new ReportService(executor);
        this.revenue = new RevenueService(executor);
        this.sales = new SalesService(executor);
        this.stream = new StreamService(executor);
    }

    /** Creates a new {@link FastBiClient} from the given configuration. */
    public static FastBiClient create(FastBiConfig config) {
        return new FastBiClient(config);
    }

    public AuthService auth()                  { return auth; }
    public AccountingService accounting()      { return accounting; }
    public AiService ai()                      { return ai; }
    public AnalyticsService analytics()        { return analytics; }
    public ConnectionService connections()     { return connections; }
    public DashboardService dashboards()       { return dashboards; }
    public ExportService exports()             { return exports; }
    public GrossMarginService grossMargin()    { return grossMargin; }
    public KpiService kpis()                   { return kpis; }
    public McpService mcp()                    { return mcp; }
    public MlService ml()                      { return ml; }
    public OrganizationService organizations() { return organizations; }
    public ReportService reports()             { return reports; }
    public RevenueService revenue()            { return revenue; }
    public SalesService sales()                { return sales; }
    public StreamService stream()              { return stream; }
}
