package io.fastbi.sdk.kpi;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class CreateKpiRequest {
    private String code;
    private String name;
    private String organizationName;
    private String category;
    private double currentValue;
    private double targetValue;
    private String unit;
    private String reportingPeriod;
    private String applicableRegion;
    private boolean alertEnabled;
    private Double alertThreshold;
}
