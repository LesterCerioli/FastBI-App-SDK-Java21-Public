package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class GenerateNarrativeRequest {
    private String runId;
    private String organizationName;
    private String language;
}
