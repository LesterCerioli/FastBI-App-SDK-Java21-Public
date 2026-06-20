package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class TransitionRunRequest {
    private String targetStage;
    private Map<String, Object> metadata;
}
