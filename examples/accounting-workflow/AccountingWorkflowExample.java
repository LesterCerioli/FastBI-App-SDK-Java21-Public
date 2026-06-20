import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.accounting.*;

import java.util.List;
import java.util.Map;

/**
 * Demonstrates accounting workflow templates, fiscal-year workflows, and compliance calendar.
 */
public class AccountingWorkflowExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        // Create a tax workflow template
        AccountingTemplate template = client.accounting().createTemplate(
                CreateAccountingTemplateRequest.builder()
                        .name("ICMS Monthly")
                        .category("tax")
                        .taxRegime("simples_nacional")
                        .structure(Map.of("steps", List.of("collect", "calculate", "file")))
                        .build());
        System.out.printf("Template: %s [%s]%n", template.getName(), template.getCategory());

        // List all templates
        List<AccountingTemplate> all = client.accounting().getAllTemplates();
        System.out.printf("Total templates: %d%n", all.size());

        // Templates by tax regime
        List<AccountingTemplate> byRegime = client.accounting().getTemplatesByTaxRegime("simples_nacional");
        System.out.printf("Templates for 'simples_nacional': %d%n", byRegime.size());

        // Create a workflow for a fiscal year
        Map<String, Object> workflow = client.accounting().createWorkflowFromTemplate(
                CreateWorkflowFromTemplateRequest.builder()
                        .templateName("ICMS Monthly")
                        .templateCategory("tax")
                        .fiscalYear(2025)
                        .build());
        System.out.println("Workflow: " + workflow);

        // Compliance calendar
        Map<String, Object> calendar = client.accounting().getComplianceCalendar("2025");
        System.out.println("Calendar keys: " + calendar.keySet());
    }
}
