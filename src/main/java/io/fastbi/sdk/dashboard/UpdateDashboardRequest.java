package io.fastbi.sdk.dashboard;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class UpdateDashboardRequest {
    private String name;
    private Map<String, Object> layout;
}
