package io.fastbi.sdk.http;

import io.fastbi.sdk.stream.SseEvent;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Parses an SSE (Server-Sent Events) stream from an InputStream into a lazy {@link Stream} of {@link SseEvent}.
 * <p>
 * The caller must close the stream after use to release the underlying HTTP connection.
 */
public final class SseParser {

    private SseParser() {}

    public static Stream<SseEvent> parse(InputStream input) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        SseIterator iterator = new SseIterator(reader);
        Spliterator<SseEvent> spliterator = Spliterators.spliteratorUnknownSize(iterator, Spliterator.ORDERED);
        return StreamSupport.stream(spliterator, false).onClose(() -> {
            try {
                reader.close();
            } catch (IOException ignored) {}
        });
    }

    private static class SseIterator implements Iterator<SseEvent> {

        private final BufferedReader reader;
        private SseEvent next;
        private boolean done;

        SseIterator(BufferedReader reader) {
            this.reader = reader;
        }

        @Override
        public boolean hasNext() {
            if (next != null) return true;
            if (done) return false;
            next = readNextEvent();
            if (next == null) done = true;
            return next != null;
        }

        @Override
        public SseEvent next() {
            if (!hasNext()) throw new NoSuchElementException();
            SseEvent result = next;
            next = null;
            return result;
        }

        private SseEvent readNextEvent() {
            String id = null;
            String event = null;
            StringBuilder data = new StringBuilder();

            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.isEmpty()) {
                        if (data.length() > 0) {
                            return new SseEvent(id, event, data.toString());
                        }
                        id = null;
                        event = null;
                        data = new StringBuilder();
                        continue;
                    }
                    if (line.startsWith("id:")) {
                        id = line.substring(3).strip();
                    } else if (line.startsWith("event:")) {
                        event = line.substring(6).strip();
                    } else if (line.startsWith("data:")) {
                        if (data.length() > 0) data.append('\n');
                        data.append(line.substring(5).strip());
                    }
                }
            } catch (IOException ignored) {}
            return null;
        }
    }
}
