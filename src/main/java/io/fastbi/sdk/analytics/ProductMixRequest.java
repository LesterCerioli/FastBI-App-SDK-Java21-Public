package io.fastbi.sdk.analytics;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class ProductMixRequest {
    private String organizationName;
    private String startDate;
    private String endDate;
}
