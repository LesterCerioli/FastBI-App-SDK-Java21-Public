package io.fastbi.sdk.stream;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class GenerateReportStreamRequest {
    private String templateName;
    private String organizationName;
    private Map<String, Object> parameters;
}
