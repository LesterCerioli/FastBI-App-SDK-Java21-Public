package io.fastbi.sdk.report;

import lombok.Data;

import java.util.Map;

@Data
public class ReportRun {
    private String id;
    private String createdAt;
    private String stage;
    private String status;
    private String templateName;
    private Map<String, Object> metadata;
}
