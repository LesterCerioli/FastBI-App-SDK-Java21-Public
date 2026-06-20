package io.fastbi.sdk;

import java.net.http.HttpClient;
import java.time.Duration;

/**
 * Immutable configuration for the {@link FastBiClient}.
 * <p>
 * Build via {@link #builder()}.
 */
public final class FastBiConfig {

    public static final String DEFAULT_BASE_URL = "http://localhost:3050/api/v1";
    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

    private final String baseUrl;
    private final String clientId;
    private final String secret;
    private final Duration timeout;
    private final HttpClient httpClient;

    private FastBiConfig(Builder b) {
        this.baseUrl = b.baseUrl != null ? b.baseUrl : DEFAULT_BASE_URL;
        this.clientId = b.clientId;
        this.secret = b.secret;
        this.timeout = b.timeout != null ? b.timeout : DEFAULT_TIMEOUT;
        this.httpClient = b.httpClient != null ? b.httpClient
                : HttpClient.newBuilder()
                            .connectTimeout(Duration.ofSeconds(10))
                            .build();
    }

    public String getBaseUrl()    { return baseUrl; }
    public String getClientId()   { return clientId; }
    public String getSecret()     { return secret; }
    public Duration getTimeout()  { return timeout; }
    public HttpClient getHttpClient() { return httpClient; }

    public static Builder builder() { return new Builder(); }

    public static final class Builder {
        private String baseUrl;
        private String clientId;
        private String secret;
        private Duration timeout;
        private HttpClient httpClient;

        /** FastBI API root URL. Defaults to {@code http://localhost:3050/api/v1}. */
        public Builder baseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }

        /** API client identifier issued by the FastBI platform. */
        public Builder clientId(String clientId) { this.clientId = clientId; return this; }

        /** API client secret issued by the FastBI platform. */
        public Builder secret(String secret) { this.secret = secret; return this; }

        /** Per-request timeout (does not apply to SSE streams). Defaults to 30 s. */
        public Builder timeout(Duration timeout) { this.timeout = timeout; return this; }

        /** Override the underlying {@link HttpClient} (useful for testing or custom TLS). */
        public Builder httpClient(HttpClient httpClient) { this.httpClient = httpClient; return this; }

        public FastBiConfig build() {
            if (clientId == null || clientId.isBlank()) throw new IllegalArgumentException("clientId is required");
            if (secret == null || secret.isBlank()) throw new IllegalArgumentException("secret is required");
            return new FastBiConfig(this);
        }
    }
}
