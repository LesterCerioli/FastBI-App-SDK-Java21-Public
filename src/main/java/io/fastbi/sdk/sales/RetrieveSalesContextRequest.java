package io.fastbi.sdk.sales;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class RetrieveSalesContextRequest {
    private String query;
    private String organizationName;
    private int topK;
}
