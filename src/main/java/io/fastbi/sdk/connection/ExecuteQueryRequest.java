package io.fastbi.sdk.connection;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data @Builder @Jacksonized
public class ExecuteQueryRequest {
    private String organizationName;
    private String query;
    private List<Object> params;
    private boolean useCache;
    private int cacheTtlSeconds;
}
