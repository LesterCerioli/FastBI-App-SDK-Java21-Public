package io.fastbi.sdk.export;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class ExcelExportRequest {
    private String organizationName;
    private Map<String, Object> options;
}
