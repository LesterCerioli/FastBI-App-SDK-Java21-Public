package io.fastbi.sdk.http;

import io.fastbi.sdk.auth.TokenResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class TokenManagerTest {

    private TokenManager manager;

    @BeforeEach
    void setUp() {
        manager = new TokenManager();
    }

    @Test
    void getToken_fetchesFromSupplierOnFirstCall() {
        AtomicInteger callCount = new AtomicInteger(0);
        TokenManager.TokenSupplier supplier = () -> {
            callCount.incrementAndGet();
            return tokenWithExpiry(Instant.now().plusSeconds(600).toString());
        };

        String token = manager.getToken(supplier);

        assertThat(token).isEqualTo("test-token");
        assertThat(callCount.get()).isEqualTo(1);
    }

    @Test
    void getToken_cachesPreviousFetch() {
        AtomicInteger callCount = new AtomicInteger(0);
        TokenManager.TokenSupplier supplier = () -> {
            callCount.incrementAndGet();
            return tokenWithExpiry(Instant.now().plusSeconds(600).toString());
        };

        manager.getToken(supplier);
        manager.getToken(supplier);
        manager.getToken(supplier);

        assertThat(callCount.get()).isEqualTo(1);
    }

    @Test
    void getToken_refreshesWhenExpiredSoon() {
        AtomicInteger callCount = new AtomicInteger(0);
        // Return a token that expires in 10 seconds — within the 30-second refresh buffer
        TokenManager.TokenSupplier supplier = () -> {
            callCount.incrementAndGet();
            return tokenWithExpiry(Instant.now().plusSeconds(10).toString());
        };

        manager.getToken(supplier);
        String second = manager.getToken(supplier);

        assertThat(callCount.get()).isEqualTo(2);
        assertThat(second).isEqualTo("test-token");
    }

    @Test
    void getToken_handlesUnparsableExpiryWithFallback() {
        TokenManager.TokenSupplier supplier = () -> tokenWithExpiry("not-a-date");

        // Should not throw, should use fallback expiry (10 min from now)
        String token = manager.getToken(supplier);

        assertThat(token).isEqualTo("test-token");
    }

    @Test
    void getToken_returnsNullForNullSupplier() {
        String token = manager.getToken(null);
        assertThat(token).isNull();
    }

    @Test
    void invalidate_forcesRefreshOnNextCall() {
        AtomicInteger callCount = new AtomicInteger(0);
        TokenManager.TokenSupplier supplier = () -> {
            callCount.incrementAndGet();
            return tokenWithExpiry(Instant.now().plusSeconds(600).toString());
        };

        manager.getToken(supplier);
        manager.invalidate();
        manager.getToken(supplier);

        assertThat(callCount.get()).isEqualTo(2);
    }

    @Test
    void getToken_isThreadSafeUnderConcurrency() throws InterruptedException {
        AtomicInteger callCount = new AtomicInteger(0);
        TokenManager.TokenSupplier supplier = () -> {
            callCount.incrementAndGet();
            return tokenWithExpiry(Instant.now().plusSeconds(600).toString());
        };

        int threads = 50;
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch go = new CountDownLatch(1);
        List<String> tokens = new ArrayList<>(threads);

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        for (int i = 0; i < threads; i++) {
            pool.submit(() -> {
                ready.countDown();
                try {
                    go.await();
                    synchronized (tokens) {
                        tokens.add(manager.getToken(supplier));
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        ready.await();
        go.countDown();
        pool.shutdown();
        while (!pool.isTerminated()) Thread.onSpinWait();

        assertThat(tokens).hasSize(threads);
        assertThat(tokens).allMatch(t -> "test-token".equals(t));
        // Supplier should be called only once despite concurrent access
        assertThat(callCount.get()).isEqualTo(1);
    }

    private TokenResponse tokenWithExpiry(String expiresAt) {
        TokenResponse r = new TokenResponse();
        r.setToken("test-token");
        r.setClientId("client-1");
        r.setExpiresAt(expiresAt);
        return r;
    }
}
