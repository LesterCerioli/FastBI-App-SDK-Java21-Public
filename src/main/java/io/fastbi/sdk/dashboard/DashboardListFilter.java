package io.fastbi.sdk.dashboard;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardListFilter {
    private int limit;
    private int offset;
}
