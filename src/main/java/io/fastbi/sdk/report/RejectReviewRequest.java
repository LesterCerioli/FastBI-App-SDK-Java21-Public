package io.fastbi.sdk.report;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class RejectReviewRequest {
    private String rejectedBy;
    private String reason;
}
