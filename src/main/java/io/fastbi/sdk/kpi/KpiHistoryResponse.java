package io.fastbi.sdk.kpi;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class KpiHistoryResponse {
    private List<Map<String, Object>> data;
    private int total;
    private int limit;
    private int offset;
}
