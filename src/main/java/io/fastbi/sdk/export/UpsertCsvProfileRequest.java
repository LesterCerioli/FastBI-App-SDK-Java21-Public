package io.fastbi.sdk.export;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data @Builder @Jacksonized
public class UpsertCsvProfileRequest {
    private List<CsvFieldMapping> fields;
}
