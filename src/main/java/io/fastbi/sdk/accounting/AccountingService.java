package io.fastbi.sdk.accounting;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.List;
import java.util.Map;

/**
 * Manages accounting workflow templates, fiscal-year workflow instances, and compliance calendars.
 */
public class AccountingService {

    private final HttpExecutor executor;

    public AccountingService(HttpExecutor executor) {
        this.executor = executor;
    }

    // ── Templates ────────────────────────────────────────────────────────────

    public AccountingTemplate createTemplate(CreateAccountingTemplateRequest request) {
        return executor.post("/accounting/templates", request, new TypeReference<>() {});
    }

    public List<AccountingTemplate> getAllTemplates() {
        return executor.get("/accounting/templates", new TypeReference<>() {});
    }

    public List<AccountingTemplate> getTemplatesByCategory(String category) {
        return executor.get("/accounting/templates/category/" + category, new TypeReference<>() {});
    }

    public List<AccountingTemplate> getTemplatesByTaxRegime(String taxRegime) {
        return executor.get("/accounting/templates/tax-regime/" + taxRegime, new TypeReference<>() {});
    }

    public AccountingTemplate updateTemplate(String name, UpdateAccountingTemplateRequest request) {
        return executor.put("/accounting/templates/" + name, request, new TypeReference<>() {});
    }

    // ── Workflows ────────────────────────────────────────────────────────────

    public Map<String, Object> createWorkflowFromTemplate(CreateWorkflowFromTemplateRequest request) {
        return executor.post("/accounting/workflows", request, new TypeReference<>() {});
    }

    public List<Map<String, Object>> getWorkflowsByFiscalPeriod(String fiscalYear) {
        return executor.get("/accounting/workflows/" + fiscalYear, new TypeReference<>() {});
    }

    // ── Compliance ───────────────────────────────────────────────────────────

    public Map<String, Object> getComplianceCalendar(String fiscalYear) {
        return executor.get("/accounting/compliance-calendar/" + fiscalYear, new TypeReference<>() {});
    }
}
