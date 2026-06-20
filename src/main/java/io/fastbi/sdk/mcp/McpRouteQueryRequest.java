package io.fastbi.sdk.mcp;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class McpRouteQueryRequest {
    private String query;
    private int topK;
}
