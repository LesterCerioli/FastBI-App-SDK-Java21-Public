package io.fastbi.sdk.http;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.auth.TokenResponse;
import io.fastbi.sdk.exception.FastBiApiException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class HttpExecutorTest {

    @Mock HttpClient httpClient;
    @Mock HttpResponse<String> response;

    private HttpExecutor executor;

    @BeforeEach
    void setUp() throws Exception {
        TokenManager tokenManager = new TokenManager();
        TokenManager.TokenSupplier supplier = () -> {
            TokenResponse tr = new TokenResponse();
            tr.setToken("bearer-token");
            tr.setExpiresAt("2099-01-01T00:00:00Z");
            return tr;
        };
        executor = new HttpExecutor(httpClient, "http://localhost:3050/api/v1", tokenManager, supplier);
        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class))).thenReturn(response);
    }

    @Test
    void get_sendsGetRequestToCorrectUrl() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{\"code\":\"NET_MARGIN\"}");

        executor.get("/kpis/NET_MARGIN", new TypeReference<Map<String, Object>>() {});

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().method()).isEqualTo("GET");
        assertThat(captor.getValue().uri().toString()).isEqualTo("http://localhost:3050/api/v1/kpis/NET_MARGIN");
    }

    @Test
    void get_includesBearerTokenHeader() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{}");

        executor.get("/kpis", new TypeReference<Map<String, Object>>() {});

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().headers().firstValue("Authorization"))
                .hasValue("Bearer bearer-token");
    }

    @Test
    void post_sendsPostWithJsonBody() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{\"id\":\"1\"}");

        Map<String, String> body = Map.of("name", "test");
        executor.post("/kpis", body, new TypeReference<Map<String, Object>>() {});

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().method()).isEqualTo("POST");
        assertThat(captor.getValue().headers().firstValue("Content-Type"))
                .hasValue("application/json");
    }

    @Test
    void put_sendsCorrectMethod() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{}");

        executor.put("/kpis/CODE", Map.of("value", 1), new TypeReference<Map<String, Object>>() {});

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().method()).isEqualTo("PUT");
    }

    @Test
    void delete_sendsDeleteRequest() throws Exception {
        when(response.statusCode()).thenReturn(204);
        when(response.body()).thenReturn("");

        executor.delete("/kpis/CODE");

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().method()).isEqualTo("DELETE");
    }

    @Test
    void nonSuccessStatus_throwsFastBiApiException() throws Exception {
        when(response.statusCode()).thenReturn(404);
        when(response.body()).thenReturn("{\"error\":\"not found\"}");

        assertThatThrownBy(() -> executor.get("/kpis/MISSING", new TypeReference<Map<String, Object>>() {}))
                .isInstanceOf(FastBiApiException.class)
                .satisfies(ex -> {
                    FastBiApiException apiEx = (FastBiApiException) ex;
                    assertThat(apiEx.getStatusCode()).isEqualTo(404);
                    assertThat(apiEx.getResponseBody()).contains("not found");
                });
    }

    @Test
    void serverError_throwsFastBiApiException() throws Exception {
        when(response.statusCode()).thenReturn(500);
        when(response.body()).thenReturn("Internal Server Error");

        assertThatThrownBy(() -> executor.get("/kpis", new TypeReference<Map<String, Object>>() {}))
                .isInstanceOf(FastBiApiException.class)
                .satisfies(ex -> assertThat(((FastBiApiException) ex).getStatusCode()).isEqualTo(500));
    }

    @Test
    void postPublic_doesNotSendAuthorizationHeader() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{\"token\":\"t\",\"expires_at\":\"2099-01-01T00:00:00Z\"}");

        executor.postPublic("/auth/token", Map.of("client_id", "id"), new TypeReference<Map<String, Object>>() {});

        ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
        verify(httpClient).send(captor.capture(), any());
        assertThat(captor.getValue().headers().firstValue("Authorization")).isEmpty();
    }

    @Test
    void get_returnsDeserializedResponse() throws Exception {
        when(response.statusCode()).thenReturn(200);
        when(response.body()).thenReturn("{\"code\":\"NET_MARGIN\",\"current_value\":18.5}");

        Map<String, Object> result = executor.get("/kpis/NET_MARGIN", new TypeReference<>() {});

        assertThat(result).containsEntry("code", "NET_MARGIN");
        assertThat(result.get("current_value")).isEqualTo(18.5);
    }

    @Test
    void ioException_isWrappedInRuntimeException() throws Exception {
        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new IOException("connection refused"));

        assertThatThrownBy(() -> executor.get("/kpis", new TypeReference<Map<String, Object>>() {}))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("connection refused");
    }
}
