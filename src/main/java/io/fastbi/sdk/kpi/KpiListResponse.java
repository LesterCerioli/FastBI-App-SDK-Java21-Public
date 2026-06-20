package io.fastbi.sdk.kpi;

import lombok.Data;

import java.util.List;

@Data
public class KpiListResponse {
    private List<Kpi> data;
    private int total;
    private int limit;
    private int offset;
}
