package io.fastbi.sdk.ml;

import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Data @Builder @Jacksonized
public class BatchPredictLinearRegressionRequest {
    private List<List<Double>> features;
}
