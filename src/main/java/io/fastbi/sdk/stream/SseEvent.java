package io.fastbi.sdk.stream;

/**
 * A single Server-Sent Event received from a FastBI streaming endpoint.
 *
 * @param id    optional message identifier
 * @param event optional event type (e.g. {@code "kpi.updated"}, {@code "anomaly"})
 * @param data  the event payload (typically JSON)
 */
public record SseEvent(String id, String event, String data) {}
