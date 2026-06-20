package io.fastbi.sdk.kpi;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KpiListFilter {
    private String category;
    private String status;
    private String code;
    private String name;
    private String reportingPeriod;
    private String applicableRegion;
    private Boolean alertEnabled;
    private int limit;
    private int offset;
    private String orderBy;
    private String orderDir;
}
