package io.fastbi.sdk.http;

import io.fastbi.sdk.stream.SseEvent;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class SseParserTest {

    @Test
    void parse_singleCompleteEvent() {
        String raw = "event: kpi.updated\ndata: {\"code\":\"NET_MARGIN\"}\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events).hasSize(1);
        assertThat(events.get(0).event()).isEqualTo("kpi.updated");
        assertThat(events.get(0).data()).isEqualTo("{\"code\":\"NET_MARGIN\"}");
        assertThat(events.get(0).id()).isNull();
    }

    @Test
    void parse_eventWithId() {
        String raw = "id: 42\nevent: anomaly\ndata: {\"severity\":\"HIGH\"}\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events).hasSize(1);
        assertThat(events.get(0).id()).isEqualTo("42");
        assertThat(events.get(0).event()).isEqualTo("anomaly");
    }

    @Test
    void parse_multipleEvents() {
        String raw =
                "event: a\ndata: first\n\n" +
                "event: b\ndata: second\n\n" +
                "event: c\ndata: third\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events).hasSize(3);
        assertThat(events.get(0).data()).isEqualTo("first");
        assertThat(events.get(1).data()).isEqualTo("second");
        assertThat(events.get(2).data()).isEqualTo("third");
    }

    @Test
    void parse_dataOnlyEvent_noEventField() {
        String raw = "data: hello\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events).hasSize(1);
        assertThat(events.get(0).event()).isNull();
        assertThat(events.get(0).data()).isEqualTo("hello");
    }

    @Test
    void parse_emptyStreamReturnsNoEvents() {
        List<SseEvent> events = collect("");
        assertThat(events).isEmpty();
    }

    @Test
    void parse_eventWithNoDataIsSkipped() {
        // An event block with only an event line but no data should not be emitted
        String raw = "event: ping\n\n";
        List<SseEvent> events = collect(raw);
        assertThat(events).isEmpty();
    }

    @Test
    void parse_multiLineDataIsJoined() {
        String raw = "data: line1\ndata: line2\ndata: line3\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events).hasSize(1);
        assertThat(events.get(0).data()).isEqualTo("line1\nline2\nline3");
    }

    @Test
    void parse_stripsLeadingSpaceFromFieldValues() {
        String raw = "event: test\ndata:   {\"key\":\"value\"}\n\n";
        List<SseEvent> events = collect(raw);

        assertThat(events.get(0).data()).isEqualTo("{\"key\":\"value\"}");
    }

    @Test
    void parse_streamCanBeLimitedAndClosed() {
        String raw = "data: 1\n\n" + "data: 2\n\n" + "data: 3\n\n" + "data: 4\n\n" + "data: 5\n\n";

        List<SseEvent> events;
        try (Stream<SseEvent> stream = SseParser.parse(toStream(raw))) {
            events = stream.limit(3).toList();
        }

        assertThat(events).hasSize(3);
    }

    private List<SseEvent> collect(String raw) {
        try (Stream<SseEvent> stream = SseParser.parse(toStream(raw))) {
            return stream.toList();
        }
    }

    private InputStream toStream(String text) {
        return new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8));
    }
}
