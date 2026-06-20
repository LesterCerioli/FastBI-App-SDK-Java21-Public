package io.fastbi.sdk.spring;

import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * Spring Boot auto-configuration for the FastBI SDK.
 * <p>
 * Registers a {@link FastBiClient} bean when {@code fastbi.client-id} and
 * {@code fastbi.secret} are present in the application properties.
 */
@AutoConfiguration
@EnableConfigurationProperties(FastBiProperties.class)
public class FastBiAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public FastBiClient fastBiClient(FastBiProperties properties) {
        FastBiConfig config = FastBiConfig.builder()
                .baseUrl(properties.getBaseUrl())
                .clientId(properties.getClientId())
                .secret(properties.getSecret())
                .timeout(properties.getTimeout())
                .build();
        return FastBiClient.create(config);
    }
}
