package io.fastbi.sdk.mcp;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class McpExecuteGoalRequest {
    private String organizationName;
    private String goal;
    private String startDate;
    private String endDate;
    private String dimension;
    private int maxSkills;
}
