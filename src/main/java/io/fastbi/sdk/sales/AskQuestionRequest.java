package io.fastbi.sdk.sales;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class AskQuestionRequest {
    private String question;
    private String organizationName;
}
