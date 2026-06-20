package io.fastbi.sdk.dashboard;

import lombok.Data;

import java.util.Map;

@Data
public class Widget {
    private String id;
    private String title;
    private String type;
    private Map<String, Object> config;
    private String dashboardSlug;
    private Map<String, Object> position;
    private String createdAt;
    private String updatedAt;
}
