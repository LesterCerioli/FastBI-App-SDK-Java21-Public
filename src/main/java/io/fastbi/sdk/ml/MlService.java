package io.fastbi.sdk.ml;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;

import java.util.Map;

/**
 * Machine learning endpoints: train, predict, and inspect linear regression models.
 */
public class MlService {

    private final HttpExecutor executor;

    public MlService(HttpExecutor executor) {
        this.executor = executor;
    }

    public Map<String, Object> trainLinearRegression(TrainLinearRegressionRequest request) {
        return executor.post("/ml/linear-regression/train", request, new TypeReference<>() {});
    }

    public Map<String, Object> predictLinearRegression(PredictLinearRegressionRequest request) {
        return executor.post("/ml/linear-regression/predict", request, new TypeReference<>() {});
    }

    public Map<String, Object> batchPredictLinearRegression(BatchPredictLinearRegressionRequest request) {
        return executor.post("/ml/linear-regression/batch-predict", request, new TypeReference<>() {});
    }

    public Map<String, Object> linearRegressionHealth() {
        return executor.get("/ml/linear-regression/health", new TypeReference<>() {});
    }

    public Map<String, Object> linearRegressionInfo() {
        return executor.get("/ml/linear-regression/info", new TypeReference<>() {});
    }
}
