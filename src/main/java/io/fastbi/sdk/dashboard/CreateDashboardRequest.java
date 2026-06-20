package io.fastbi.sdk.dashboard;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateDashboardRequest {
    private String name;
    private String organizationName;
    private String templateId;
    private Map<String, Object> layout;
}
