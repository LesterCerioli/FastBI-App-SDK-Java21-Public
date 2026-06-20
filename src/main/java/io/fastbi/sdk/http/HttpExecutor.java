package io.fastbi.sdk.http;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.fastbi.sdk.exception.FastBiApiException;
import io.fastbi.sdk.stream.SseEvent;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.stream.Stream;

/**
 * Low-level HTTP execution layer used by all FastBI service classes.
 * <p>
 * Uses {@link java.net.http.HttpClient} (Java 11+) — no additional framework required.
 */
public final class HttpExecutor {

    public static final ObjectMapper MAPPER = new ObjectMapper()
            .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .registerModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private final HttpClient httpClient;
    private final String baseUrl;
    private final TokenManager tokenManager;
    private final TokenManager.TokenSupplier tokenSupplier;

    public HttpExecutor(HttpClient httpClient, String baseUrl,
                        TokenManager tokenManager, TokenManager.TokenSupplier tokenSupplier) {
        this.httpClient = httpClient;
        this.baseUrl = baseUrl;
        this.tokenManager = tokenManager;
        this.tokenSupplier = tokenSupplier;
    }

    public <T> T get(String path, TypeReference<T> type) {
        return execute("GET", path, null, type, true);
    }

    public <T> T post(String path, Object body, TypeReference<T> type) {
        return execute("POST", path, body, type, true);
    }

    public <T> T put(String path, Object body, TypeReference<T> type) {
        return execute("PUT", path, body, type, true);
    }

    public void delete(String path) {
        execute("DELETE", path, null, null, true);
    }

    /** Sends a request without authentication (used for token generation). */
    public <T> T postPublic(String path, Object body, TypeReference<T> type) {
        return execute("POST", path, body, type, false);
    }

    /** Opens a streaming SSE connection. The caller must close the returned {@link Stream} when done. */
    public Stream<SseEvent> stream(String method, String path, Object body) {
        String token = tokenManager.getToken(tokenSupplier);
        HttpRequest request = buildRequest(method, path, body, token, "text/event-stream");
        HttpResponse<InputStream> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("FastBI SSE stream open failed: " + e.getMessage(), e);
        }
        if (!isSuccess(response.statusCode())) {
            try { response.body().close(); } catch (IOException ignored) {}
            throw new FastBiApiException(response.statusCode(), "SSE stream open failed");
        }
        return SseParser.parse(response.body());
    }

    private <T> T execute(String method, String path, Object body, TypeReference<T> type, boolean authenticated) {
        String token = authenticated ? tokenManager.getToken(tokenSupplier) : null;
        HttpRequest request = buildRequest(method, path, body, token, "application/json");
        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("FastBI HTTP request failed: " + e.getMessage(), e);
        }
        if (!isSuccess(response.statusCode())) {
            throw new FastBiApiException(response.statusCode(), response.body());
        }
        if (type == null || response.body() == null || response.body().isBlank()) {
            return null;
        }
        try {
            return MAPPER.readValue(response.body(), type);
        } catch (IOException e) {
            throw new RuntimeException("FastBI response deserialization failed: " + e.getMessage(), e);
        }
    }

    private HttpRequest buildRequest(String method, String path, Object body, String token, String acceptHeader) {
        byte[] bodyBytes = new byte[0];
        if (body != null) {
            try {
                bodyBytes = MAPPER.writeValueAsBytes(body);
            } catch (IOException e) {
                throw new RuntimeException("FastBI request serialization failed: " + e.getMessage(), e);
            }
        }

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + path))
                .header("Accept", acceptHeader);

        if (token != null && !token.isBlank()) {
            builder.header("Authorization", "Bearer " + token);
        }

        final byte[] finalBodyBytes = bodyBytes;
        switch (method) {
            case "POST" -> builder.POST(body != null
                    ? HttpRequest.BodyPublishers.ofByteArray(finalBodyBytes)
                    : HttpRequest.BodyPublishers.noBody())
                    .header("Content-Type", "application/json");
            case "PUT" -> builder.PUT(body != null
                    ? HttpRequest.BodyPublishers.ofByteArray(finalBodyBytes)
                    : HttpRequest.BodyPublishers.noBody())
                    .header("Content-Type", "application/json");
            case "DELETE" -> builder.DELETE();
            default -> builder.GET();
        }

        return builder.build();
    }

    private boolean isSuccess(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }
}
