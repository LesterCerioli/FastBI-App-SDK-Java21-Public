package io.fastbi.sdk.export;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data @Builder @Jacksonized
public class CsvFieldMapping {
    private String sourceField;
    private String columnName;
    private int order;
}
