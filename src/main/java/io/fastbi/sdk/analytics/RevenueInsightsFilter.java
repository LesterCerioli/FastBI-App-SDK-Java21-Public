package io.fastbi.sdk.analytics;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RevenueInsightsFilter {
    private String startDate;
    private String endDate;
    private String category;
    private String region;
}
