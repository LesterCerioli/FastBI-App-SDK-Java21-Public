package io.fastbi.sdk.ml;

import com.fasterxml.jackson.core.type.TypeReference;
import io.fastbi.sdk.http.HttpExecutor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class MlServiceTest {

    @Mock HttpExecutor executor;
    private MlService service;

    @BeforeEach
    void setUp() {
        service = new MlService(executor);
    }

    @Test
    void trainLinearRegression_postsToTrainEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("coefficients", List.of()));

        service.trainLinearRegression(TrainLinearRegressionRequest.builder()
                .features(List.of(List.of(1.0, 2.0), List.of(3.0, 4.0)))
                .labels(List.of(10.0, 20.0))
                .build());

        verify(executor).post(eq("/ml/linear-regression/train"), any(), any());
    }

    @Test
    void predictLinearRegression_postsToPredictEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("prediction", 15.0));

        service.predictLinearRegression(PredictLinearRegressionRequest.builder()
                .features(List.of(2.0, 3.0))
                .build());

        verify(executor).post(eq("/ml/linear-regression/predict"), any(), any());
    }

    @Test
    void batchPredictLinearRegression_postsToBatchPredictEndpoint() {
        when(executor.post(anyString(), any(), any(TypeReference.class))).thenReturn(Map.of("predictions", List.of()));

        service.batchPredictLinearRegression(BatchPredictLinearRegressionRequest.builder()
                .features(List.of(List.of(1.0, 2.0), List.of(3.0, 4.0)))
                .build());

        verify(executor).post(eq("/ml/linear-regression/batch-predict"), any(), any());
    }

    @Test
    void linearRegressionHealth_getsFromHealthEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("status", "ok"));

        service.linearRegressionHealth();

        verify(executor).get(eq("/ml/linear-regression/health"), any());
    }

    @Test
    void linearRegressionInfo_getsFromInfoEndpoint() {
        when(executor.get(anyString(), any(TypeReference.class))).thenReturn(Map.of("version", "1.0"));

        service.linearRegressionInfo();

        verify(executor).get(eq("/ml/linear-regression/info"), any());
    }
}
