package io.fastbi.sdk.export;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class PdfRenderRequest {
    private String organizationName;
    private String brandName;
    private Map<String, Object> options;
}
