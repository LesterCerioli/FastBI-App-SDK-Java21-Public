package io.fastbi.sdk.report;

import lombok.Data;

@Data
public class ReportSchedule {
    private String name;
    private String templateName;
    private String cronExpr;
    private boolean enabled;
    private String createdAt;
    private String updatedAt;
}
