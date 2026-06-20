package io.fastbi.sdk.mcp;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class McpInsightRequest {
    private String organizationName;
    private String startDate;
    private String endDate;
}
