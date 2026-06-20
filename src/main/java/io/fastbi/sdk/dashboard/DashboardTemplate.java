package io.fastbi.sdk.dashboard;

import lombok.Data;

import java.util.Map;

@Data
public class DashboardTemplate {
    private String id;
    private String name;
    private String description;
    private Map<String, Object> layout;
    private String createdAt;
    private String updatedAt;
}
