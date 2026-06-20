import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.ml.*;

import java.util.List;
import java.util.Map;

/**
 * Demonstrates training a linear regression model, inspecting it, and running predictions.
 */
public class MlRegressionExample {

    public static void main(String[] args) {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        // Train with synthetic data: y = 3x₁ + 2x₂
        Map<String, Object> trainResult = client.ml().trainLinearRegression(
                TrainLinearRegressionRequest.builder()
                        .features(List.of(
                                List.of(1.0, 2.0),
                                List.of(3.0, 4.0),
                                List.of(5.0, 6.0),
                                List.of(7.0, 8.0)))
                        .labels(List.of(7.0, 17.0, 27.0, 37.0))
                        .build());
        System.out.println("Training result: " + trainResult);

        // Model info
        Map<String, Object> info = client.ml().linearRegressionInfo();
        System.out.println("Model info: " + info);

        // Single prediction
        Map<String, Object> prediction = client.ml().predictLinearRegression(
                PredictLinearRegressionRequest.builder()
                        .features(List.of(9.0, 10.0))
                        .build());
        System.out.println("Prediction: " + prediction);

        // Batch prediction
        Map<String, Object> batch = client.ml().batchPredictLinearRegression(
                BatchPredictLinearRegressionRequest.builder()
                        .features(List.of(
                                List.of(11.0, 12.0),
                                List.of(13.0, 14.0),
                                List.of(15.0, 16.0)))
                        .build());
        System.out.println("Batch predictions: " + batch);

        // Health check
        Map<String, Object> health = client.ml().linearRegressionHealth();
        System.out.println("Model health: " + health);
    }
}
