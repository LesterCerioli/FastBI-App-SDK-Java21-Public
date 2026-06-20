package io.fastbi.sdk.kpi;

import lombok.Data;

@Data
public class Kpi {
    private String id;
    private String code;
    private String name;
    private String organizationId;
    private String organizationName;
    private String category;
    private String status;
    private double currentValue;
    private double targetValue;
    private String unit;
    private String reportingPeriod;
    private String applicableRegion;
    private boolean alertEnabled;
    private Double alertThreshold;
    private String createdBy;
    private String updatedBy;
    private String createdAt;
    private String updatedAt;
}
