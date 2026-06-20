package io.fastbi.sdk.organization;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class OrganizationServiceTest {

    @Mock HttpExecutor executor;
    private OrganizationService service;

    @BeforeEach
    void setUp() {
        service = new OrganizationService(executor);
    }

    @Test
    void createBrandConfig_postsToOrgBrandEndpoint() {
        BrandConfig brand = new BrandConfig();
        brand.setBrandName("acme-brand");
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(brand);

        BrandConfig result = service.createBrandConfig(
                CreateBrandConfigRequest.builder()
                        .brandName("acme-brand")
                        .primaryColor("#FF5733")
                        .logoUrl("https://acme.com/logo.png")
                        .organizationName("Acme Corp")
                        .build());

        assertThat(result.getBrandName()).isEqualTo("acme-brand");
        verify(executor).post(eq("/organizations/brand"), any(), any());
    }

    @Test
    void updateBrandConfig_putsToOrgBrandWithQueryParam() {
        when(executor.put(anyString(), any(), any(TypeReference.class))).thenReturn(new BrandConfig());

        service.updateBrandConfig("Acme Corp",
                UpdateBrandConfigRequest.builder()
                        .primaryColor("#000000")
                        .build());

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).put(path.capture(), any(), any());
        assertThat(path.getValue()).contains("/organizations/brand");
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).contains("Acme");
    }

    @Test
    void getBrandConfig_getsWithOrgNameQueryParam() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new BrandConfig());

        service.getBrandConfig("Acme Corp");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).contains("/organizations/brand");
        assertThat(path.getValue()).contains("organization_name");
        assertThat(path.getValue()).doesNotContain(" ");
    }

    @Test
    void getBrandConfig_urlEncodesOrgName() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(new BrandConfig());

        service.getBrandConfig("Acme & Partners");

        ArgumentCaptor<String> path = ArgumentCaptor.forClass(String.class);
        verify(executor).get(path.capture(), any());
        assertThat(path.getValue()).doesNotContain("&");
        assertThat(path.getValue()).contains("%");
    }
}
