import io.fastbi.sdk.FastBiClient;
import io.fastbi.sdk.FastBiConfig;
import io.fastbi.sdk.stream.CreatePipelineRequest;
import io.fastbi.sdk.stream.SseEvent;

import java.util.stream.Stream;

/**
 * Demonstrates real-time SSE streams for KPIs, anomalies, and pipelines.
 * <p>
 * Streams must be closed with try-with-resources to release HTTP connections.
 */
public class StreamingExample {

    public static void main(String[] args) throws InterruptedException {
        FastBiClient client = FastBiClient.create(FastBiConfig.builder()
                .baseUrl(System.getenv("FASTBI_BASE_URL"))
                .clientId(System.getenv("FASTBI_CLIENT_ID"))
                .secret(System.getenv("FASTBI_SECRET"))
                .build());

        // Live KPI feed — take first 10 events then close
        System.out.println("=== KPI Stream (first 10 events) ===");
        try (Stream<SseEvent> events = client.stream().kpis()) {
            events.limit(10).forEach(e ->
                    System.out.printf("[%s] %s%n", e.event(), e.data()));
        }

        // Anomaly monitoring for a specific org
        System.out.println("=== Anomaly Stream for 'Acme Corp' (first 5 events) ===");
        try (Stream<SseEvent> anomalies = client.stream().anomaliesByOrg("Acme Corp")) {
            anomalies.limit(5).forEach(e ->
                    System.out.printf("ANOMALY [%s] %s%n", e.event(), e.data()));
        }

        // Create and stream an aggregation pipeline
        client.stream().createPipeline(CreatePipelineRequest.builder()
                .name("revenue-agg")
                .organizationName("Acme Corp")
                .build());

        System.out.println("=== Pipeline Stream (first 20 events) ===");
        try (Stream<SseEvent> pipeline = client.stream().streamPipeline("revenue-agg")) {
            pipeline.limit(20).forEach(e ->
                    System.out.printf("[%s] %s%n", e.event(), e.data()));
        }

        client.stream().stopPipeline("revenue-agg");
        System.out.println("Pipeline stopped.");
    }
}
