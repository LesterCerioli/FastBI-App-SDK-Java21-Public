package io.fastbi.sdk.kpi;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class UpdateKpiRequest {
    private String organizationName;
    private String name;
    private String category;
    private Double currentValue;
    private Double targetValue;
    private String unit;
    private String reportingPeriod;
    private String applicableRegion;
    private Boolean alertEnabled;
    private Double alertThreshold;
}
