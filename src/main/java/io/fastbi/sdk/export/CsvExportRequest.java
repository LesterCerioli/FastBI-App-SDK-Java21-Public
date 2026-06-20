package io.fastbi.sdk.export;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class CsvExportRequest {
    private String organizationName;
    private String profileName;
    private Map<String, Object> options;
}
