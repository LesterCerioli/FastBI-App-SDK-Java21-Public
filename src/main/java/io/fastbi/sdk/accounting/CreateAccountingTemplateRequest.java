package io.fastbi.sdk.accounting;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateAccountingTemplateRequest {
    private String name;
    private String category;
    private Map<String, Object> structure;
    private String taxRegime;
    private String fiscalPeriod;
    private String regulatoryBody;
}
