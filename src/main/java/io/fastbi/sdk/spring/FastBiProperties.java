package io.fastbi.sdk.spring;

import io.fastbi.sdk.FastBiConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Spring Boot configuration properties for the FastBI SDK.
 * <p>
 * Bind in {@code application.yml}:
 * <pre>
 * fastbi:
 *   base-url: https://your-fastbi-instance.com/api/v1
 *   client-id: your-client-id
 *   secret: your-secret
 *   timeout: 30s
 * </pre>
 */
@ConfigurationProperties(prefix = "fastbi")
public class FastBiProperties {

    /** FastBI API root URL. Defaults to {@code http://localhost:3050/api/v1}. */
    private String baseUrl = FastBiConfig.DEFAULT_BASE_URL;

    /** API client identifier. */
    private String clientId;

    /** API client secret. */
    private String secret;

    /** Per-request HTTP timeout. Defaults to 30 seconds. */
    private Duration timeout = FastBiConfig.DEFAULT_TIMEOUT;

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getSecret() { return secret; }
    public void setSecret(String secret) { this.secret = secret; }

    public Duration getTimeout() { return timeout; }
    public void setTimeout(Duration timeout) { this.timeout = timeout; }
}
