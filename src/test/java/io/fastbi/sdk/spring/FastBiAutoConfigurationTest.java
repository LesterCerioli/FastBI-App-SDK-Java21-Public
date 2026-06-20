package io.fastbi.sdk.spring;

import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class FastBiAutoConfigurationTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(FastBiAutoConfiguration.class));

    @Test
    void fastBiClient_registeredWhenCredentialsProvided() {
        contextRunner
                .withPropertyValues(
                        "fastbi.client-id=test-client",
                        "fastbi.secret=test-secret")
                .run(ctx -> assertThat(ctx).hasSingleBean(FastBiClient.class));
    }

    @Test
    void fastBiClient_contextFailsWhenClientIdMissing() {
        // FastBiConfig.builder().build() throws when clientId is null — the context should fail
        contextRunner
                .withPropertyValues("fastbi.secret=test-secret")
                .run(ctx -> assertThat(ctx).hasFailed());
    }

    @Test
    void fastBiClient_contextFailsWhenSecretMissing() {
        contextRunner
                .withPropertyValues("fastbi.client-id=test-client")
                .run(ctx -> assertThat(ctx).hasFailed());
    }

    @Test
    void fastBiClient_usesCustomBaseUrlWhenProvided() {
        contextRunner
                .withPropertyValues(
                        "fastbi.client-id=id",
                        "fastbi.secret=sec",
                        "fastbi.base-url=https://fastbi.example.com/api/v1")
                .run(ctx -> assertThat(ctx).hasSingleBean(FastBiClient.class));
    }

    @Test
    void fastBiClient_backingOffWhenBeanAlreadyPresent() {
        contextRunner
                .withPropertyValues(
                        "fastbi.client-id=id",
                        "fastbi.secret=sec")
                .withBean(FastBiClient.class, () -> FastBiClient.create(
                        FastBiConfig.builder()
                                .clientId("custom")
                                .secret("custom-secret")
                                .build()))
                .run(ctx -> assertThat(ctx).hasSingleBean(FastBiClient.class));
    }
}
