package io.fastbi.sdk.accounting;

import lombok.Data;

import java.util.Map;

@Data
public class AccountingTemplate {
    private String name;
    private String category;
    private Map<String, Object> structure;
    private String taxRegime;
    private String fiscalPeriod;
    private String regulatoryBody;
    private String createdAt;
    private String updatedAt;
}
