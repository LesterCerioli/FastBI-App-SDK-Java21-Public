package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class UpdateScheduleRequest {
    private String cronExpr;
    private Boolean enabled;
    private Map<String, Object> parameters;
}
