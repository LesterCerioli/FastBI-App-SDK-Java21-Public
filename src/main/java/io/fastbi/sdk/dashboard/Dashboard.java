package io.fastbi.sdk.dashboard;

import lombok.Data;

import java.util.Map;

@Data
public class Dashboard {
    private String id;
    private String slug;
    private String name;
    private String organizationName;
    private String templateId;
    private Map<String, Object> layout;
    private String createdAt;
    private String updatedAt;
}
