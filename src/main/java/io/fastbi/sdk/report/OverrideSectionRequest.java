package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class OverrideSectionRequest {
    private Map<String, Object> override;
    private String updatedBy;
}
