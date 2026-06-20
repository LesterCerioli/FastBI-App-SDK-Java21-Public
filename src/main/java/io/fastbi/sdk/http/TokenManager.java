package io.fastbi.sdk.http;

import io.fastbi.sdk.auth.TokenResponse;

import java.time.Instant;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Thread-safe token cache that refreshes the bearer token 30 seconds before expiry.
 */
public class TokenManager {

    private static final long REFRESH_BUFFER_SECONDS = 30;

    private final ReentrantLock lock = new ReentrantLock();
    private volatile TokenState state;

    /**
     * Returns the current valid token, fetching a new one from {@code supplier} if needed.
     * Returns {@code null} when supplier is null (unauthenticated callers).
     */
    public String getToken(TokenSupplier supplier) {
        if (supplier == null) return null;
        TokenState current = state;
        if (current != null && !current.isExpiredSoon()) {
            return current.token();
        }
        lock.lock();
        try {
            current = state;
            if (current != null && !current.isExpiredSoon()) {
                return current.token();
            }
            TokenResponse response = supplier.fetch();
            Instant expiresAt = parseExpiry(response.getExpiresAt());
            state = new TokenState(response.getToken(), expiresAt);
            return state.token();
        } finally {
            lock.unlock();
        }
    }

    public void invalidate() {
        state = null;
    }

    private Instant parseExpiry(String expiresAt) {
        if (expiresAt == null || expiresAt.isBlank()) {
            return Instant.now().plusSeconds(600);
        }
        try {
            return Instant.parse(expiresAt);
        } catch (Exception e) {
            return Instant.now().plusSeconds(600);
        }
    }

    private record TokenState(String token, Instant expiresAt) {
        boolean isExpiredSoon() {
            return Instant.now().isAfter(expiresAt.minusSeconds(REFRESH_BUFFER_SECONDS));
        }
    }

    @FunctionalInterface
    public interface TokenSupplier {
        TokenResponse fetch();
    }
}
