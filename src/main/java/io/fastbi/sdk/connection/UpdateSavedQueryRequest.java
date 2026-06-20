package io.fastbi.sdk.connection;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class UpdateSavedQueryRequest {
    private String query;
    private String description;
}
