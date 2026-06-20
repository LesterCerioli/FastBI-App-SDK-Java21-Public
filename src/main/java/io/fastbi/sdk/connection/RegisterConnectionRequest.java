package io.fastbi.sdk.connection;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class RegisterConnectionRequest {
    private String organizationName;
    private String connectionName;
    private String host;
    private int port;
    private String databaseName;
    private String username;
    private String password;
    @JsonProperty("db_type")
    private DbType dbType;
    private String sslMode;
    private int maxRowsLimit;
    private int queryTimeoutSeconds;
}
