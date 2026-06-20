package io.fastbi.sdk.accounting;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateWorkflowFromTemplateRequest {
    private String templateName;
    private String templateCategory;
    private int fiscalYear;
    private String fiscalPeriod;
    private String name;
    private Map<String, Object> customization;
}
