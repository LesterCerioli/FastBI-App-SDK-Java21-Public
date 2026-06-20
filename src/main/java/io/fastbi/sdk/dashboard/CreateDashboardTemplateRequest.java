package io.fastbi.sdk.dashboard;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateDashboardTemplateRequest {
    private String name;
    private String description;
    private Map<String, Object> layout;
}
