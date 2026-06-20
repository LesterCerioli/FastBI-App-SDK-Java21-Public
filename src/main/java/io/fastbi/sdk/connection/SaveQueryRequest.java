package io.fastbi.sdk.connection;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class SaveQueryRequest {
    private String organizationName;
    private String name;
    private String connectionName;
    private String query;
    private String description;
}
