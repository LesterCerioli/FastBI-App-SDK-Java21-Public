package io.fastbi.sdk.auth;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class AuthServiceTest {

    @Mock HttpExecutor executor;
    private AuthService service;

    @BeforeEach
    void setUp() {
        service = new AuthService(executor);
    }

    @Test
    void generateToken_usesPostPublicToAvoidCircularAuth() {
        TokenResponse resp = new TokenResponse();
        resp.setToken("jwt-token");
        resp.setExpiresAt("2099-01-01T00:00:00Z");
        when(executor.postPublic(anyString(), any(), any(TypeReference.class))).thenReturn(resp);

        TokenResponse result = service.generateToken("client-id", "client-secret");

        assertThat(result.getToken()).isEqualTo("jwt-token");
        verify(executor).postPublic(eq("/auth/token"), any(), any());
    }

    @Test
    void generateToken_sendsCredentialsInBody() {
        when(executor.postPublic(anyString(), any(), any(TypeReference.class))).thenReturn(new TokenResponse());

        service.generateToken("my-client", "my-secret");

        ArgumentCaptor<Object> body = ArgumentCaptor.forClass(Object.class);
        verify(executor).postPublic(anyString(), body.capture(), any());
        // body is a Map<String,String>
        @SuppressWarnings("unchecked")
        Map<String, String> bodyMap = (Map<String, String>) body.getValue();
        assertThat(bodyMap).containsEntry("client_id", "my-client");
        assertThat(bodyMap).containsEntry("secret", "my-secret");
    }

    @Test
    void validateToken_usesPostPublic() {
        when(executor.postPublic(anyString(), any(), any(TypeReference.class))).thenReturn(new ValidateResponse());

        service.validateToken("my-token");

        verify(executor).postPublic(eq("/auth/validate"), any(), any());
    }

    @Test
    void validateToken_sendsTokenInBody() {
        when(executor.postPublic(anyString(), any(), any(TypeReference.class))).thenReturn(new ValidateResponse());

        service.validateToken("bearer-abc123");

        ArgumentCaptor<Object> body = ArgumentCaptor.forClass(Object.class);
        verify(executor).postPublic(anyString(), body.capture(), any());
        @SuppressWarnings("unchecked")
        Map<String, String> bodyMap = (Map<String, String>) body.getValue();
        assertThat(bodyMap).containsEntry("token", "bearer-abc123");
    }
}
