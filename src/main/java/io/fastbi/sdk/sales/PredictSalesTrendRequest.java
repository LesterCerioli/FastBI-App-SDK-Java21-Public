package io.fastbi.sdk.sales;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class PredictSalesTrendRequest {
    private String organizationName;
    private int monthsAhead;
    private String productCategory;
    private String region;
}
