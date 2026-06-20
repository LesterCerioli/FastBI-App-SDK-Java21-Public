package io.fastbi.sdk.connection;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data @Builder @Jacksonized
public class BatchQueryItem {
    private String connectionName;
    private String query;
    private List<Object> params;
}
