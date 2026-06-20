package io.fastbi.sdk.grossmargin;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import io.fastbi.sdk.revenue.GrossMarginService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class GrossMarginServiceTest {

    @Mock HttpExecutor executor;
    private GrossMarginService service;

    @BeforeEach
    void setUp() {
        service = new GrossMarginService(executor);
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of());
    }

    @Test
    void overall_getsFromRootGrossMarginEndpoint() {
        service.overall();
        verify(executor).get(eq("/reports/gross-margin"), any());
    }

    @Test
    void byProduct_getsFromByProductEndpoint() {
        service.byProduct();
        verify(executor).get(eq("/reports/gross-margin/by-product"), any());
    }

    @Test
    void byCustomerTier_getsFromCustomerTierEndpoint() {
        service.byCustomerTier();
        verify(executor).get(eq("/reports/gross-margin/by-customer-tier"), any());
    }

    @Test
    void byRegion_getsFromRegionEndpoint() {
        service.byRegion();
        verify(executor).get(eq("/reports/gross-margin/by-region"), any());
    }

    @Test
    void byChannel_getsFromChannelEndpoint() {
        service.byChannel();
        verify(executor).get(eq("/reports/gross-margin/by-channel"), any());
    }

    @Test
    void forecast_getsFromForecastEndpoint() {
        service.forecast();
        verify(executor).get(eq("/reports/gross-margin/forecast"), any());
    }
}
