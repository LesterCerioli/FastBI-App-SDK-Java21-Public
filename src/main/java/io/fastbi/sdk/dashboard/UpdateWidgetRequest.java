package io.fastbi.sdk.dashboard;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class UpdateWidgetRequest {
    private String title;
    private String type;
    private Map<String, Object> config;
    private Map<String, Object> position;
}
