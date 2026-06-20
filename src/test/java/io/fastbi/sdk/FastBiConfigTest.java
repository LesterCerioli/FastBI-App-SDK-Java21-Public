package io.fastbi.sdk;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FastBiConfigTest {

    @Test
    void build_appliesDefaultBaseUrl() {
        FastBiConfig config = FastBiConfig.builder()
                .clientId("id")
                .secret("secret")
                .build();

        assertThat(config.getBaseUrl()).isEqualTo(FastBiConfig.DEFAULT_BASE_URL);
    }

    @Test
    void build_appliesDefaultTimeout() {
        FastBiConfig config = FastBiConfig.builder()
                .clientId("id")
                .secret("secret")
                .build();

        assertThat(config.getTimeout()).isEqualTo(FastBiConfig.DEFAULT_TIMEOUT);
    }

    @Test
    void build_createsDefaultHttpClient() {
        FastBiConfig config = FastBiConfig.builder()
                .clientId("id")
                .secret("secret")
                .build();

        assertThat(config.getHttpClient()).isNotNull();
    }

    @Test
    void build_overridesBaseUrl() {
        FastBiConfig config = FastBiConfig.builder()
                .baseUrl("https://custom.example.com/api/v1")
                .clientId("id")
                .secret("secret")
                .build();

        assertThat(config.getBaseUrl()).isEqualTo("https://custom.example.com/api/v1");
    }

    @Test
    void build_overridesTimeout() {
        FastBiConfig config = FastBiConfig.builder()
                .clientId("id")
                .secret("secret")
                .timeout(Duration.ofSeconds(60))
                .build();

        assertThat(config.getTimeout()).isEqualTo(Duration.ofSeconds(60));
    }

    @Test
    void build_storesCredentials() {
        FastBiConfig config = FastBiConfig.builder()
                .clientId("my-client")
                .secret("my-secret")
                .build();

        assertThat(config.getClientId()).isEqualTo("my-client");
        assertThat(config.getSecret()).isEqualTo("my-secret");
    }

    @Test
    void build_throwsWhenClientIdMissing() {
        assertThatThrownBy(() -> FastBiConfig.builder().secret("s").build())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("clientId");
    }

    @Test
    void build_throwsWhenSecretMissing() {
        assertThatThrownBy(() -> FastBiConfig.builder().clientId("id").build())
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("secret");
    }

    @Test
    void build_throwsWhenClientIdBlank() {
        assertThatThrownBy(() -> FastBiConfig.builder().clientId("  ").secret("s").build())
                .isInstanceOf(IllegalArgumentException.class);
    }
}
