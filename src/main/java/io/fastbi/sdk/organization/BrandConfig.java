package io.fastbi.sdk.organization;

import lombok.Data;

import java.util.Map;

@Data
public class BrandConfig {
    private String organizationName;
    private String primaryColor;
    private String secondaryColor;
    private String logoUrl;
    private String fontFamily;
    private Map<String, Object> custom;
    private String createdAt;
    private String updatedAt;
}
