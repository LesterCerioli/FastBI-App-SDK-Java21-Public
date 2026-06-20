package io.fastbi.sdk.analytics;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class ForecastRequest {
    private String organizationName;
    private int monthsAhead;
    private boolean includeExternalFactors;
}
