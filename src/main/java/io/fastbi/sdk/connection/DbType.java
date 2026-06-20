package io.fastbi.sdk.connection;

import com.fasterxml.jackson.annotation.JsonValue;

public enum DbType {
    POSTGRES("postgres"),
    MYSQL("mysql"),
    SQLSERVER("sqlserver");

    private final String value;

    DbType(String value) { this.value = value; }

    @JsonValue
    public String getValue() { return value; }

    @Override
    public String toString() { return value; }
}
