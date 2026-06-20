package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateScheduleRequest {
    private String name;
    private String templateName;
    private String cronExpr;
    private Map<String, Object> parameters;
}
