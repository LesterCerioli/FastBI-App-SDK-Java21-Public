package io.fastbi.sdk.revenue;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class CalculateRevenueRequest {
    private String organizationName;
    private String startDate;
    private String endDate;
    private String breakdown;
}
