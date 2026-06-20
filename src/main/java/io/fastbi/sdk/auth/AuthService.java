package io.fastbi.sdk.auth;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Provides access to FastBI authentication endpoints.
 * <p>
 * Tokens are managed automatically by the client — you only need this service
 * if you want to generate or validate tokens explicitly.
 */
public class AuthService {

    private final HttpExecutor executor;

    public AuthService(HttpExecutor executor) {
        this.executor = executor;
    }

    /**
     * Generates a short-lived JWT for the given credentials.
     * The client calls this automatically before each request.
     */
    public TokenResponse generateToken(String clientId, String secret) {
        Map<String, String> body = Map.of("client_id", clientId, "secret", secret);
        return executor.postPublic("/auth/token", body, new TypeReference<>() {});
    }

    /**
     * Validates an existing token and returns its authorization status.
     *
     * @param token the bearer token to validate
     */
    public ValidateResponse validateToken(String token) {
        Map<String, String> body = Map.of("token", token);
        return executor.postPublic("/auth/validate", body, new TypeReference<>() {});
    }
}
