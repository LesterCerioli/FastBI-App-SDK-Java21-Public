package io.fastbi.sdk.organization;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Data @Builder @Jacksonized
public class UpdateBrandConfigRequest {
    private String primaryColor;
    private String secondaryColor;
    private String logoUrl;
    private String fontFamily;
    private Map<String, Object> custom;
}
