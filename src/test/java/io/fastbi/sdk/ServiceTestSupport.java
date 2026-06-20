package io.fastbi.sdk;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * Shared setup helpers for service unit tests.
 * Each test class mocks HttpExecutor and calls these helpers to stub common return types.
 */
public final class ServiceTestSupport {

    private ServiceTestSupport() {}

    public static Map<String, Object> map(String key, Object value) {
        return Map.of(key, value);
    }

    @SuppressWarnings("unchecked")
    public static <T> void stubGet(HttpExecutor executor, T returnValue) {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(returnValue);
    }

    @SuppressWarnings("unchecked")
    public static <T> void stubPost(HttpExecutor executor, T returnValue) {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(returnValue);
    }

    @SuppressWarnings("unchecked")
    public static <T> void stubPut(HttpExecutor executor, T returnValue) {
        when(executor.put(anyString(), any(), any(TypeReference.class))).thenReturn(returnValue);
    }
}
