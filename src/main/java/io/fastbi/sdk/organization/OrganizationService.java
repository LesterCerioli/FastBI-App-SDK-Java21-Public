package io.fastbi.sdk.organization;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

/**
 * Manages organization brand configuration (colors, logo, fonts).
 */
public class OrganizationService {

    private final HttpExecutor executor;

    public OrganizationService(HttpExecutor executor) {
        this.executor = executor;
    }

    public BrandConfig createBrandConfig(CreateBrandConfigRequest request) {
        return executor.post("/organizations/brand", request, new TypeReference<>() {});
    }

    public BrandConfig updateBrandConfig(String organizationName, UpdateBrandConfigRequest request) {
        String path = "/organizations/brand?organization_name=" + encode(organizationName);
        return executor.put(path, request, new TypeReference<>() {});
    }

    public BrandConfig getBrandConfig(String organizationName) {
        String path = "/organizations/brand?organization_name=" + encode(organizationName);
        return executor.get(path, new TypeReference<>() {});
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
