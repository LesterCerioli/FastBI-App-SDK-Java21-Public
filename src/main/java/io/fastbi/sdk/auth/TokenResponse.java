package io.fastbi.sdk.auth;

import lombok.Data;

@Data
public class TokenResponse {
    private String token;
    private String clientId;
    private String expiresAt;
}
