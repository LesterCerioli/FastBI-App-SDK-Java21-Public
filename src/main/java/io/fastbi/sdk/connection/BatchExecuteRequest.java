package io.fastbi.sdk.connection;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data @Builder @Jacksonized
public class BatchExecuteRequest {
    private String organizationName;
    private List<BatchQueryItem> queries;
}
