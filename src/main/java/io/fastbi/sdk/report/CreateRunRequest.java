package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CreateRunRequest {
    private String templateName;
    private String organizationName;
    private Map<String, Object> parameters;
}
