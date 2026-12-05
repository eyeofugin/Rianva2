package de.unv.connector;

import java.util.*;

public final class Connector {

    public static final String ON_HIT = "ON_HIT";
    public static final String START_ROUND = "START_ROUND";

    private final static Map<String, List<Consumer<EventPayload>>> listeners =
            new HashMap<>();

    @FunctionalInterface
    public interface Consumer<EventPayload> {
        void accept(EventPayload payload);
    }

    public static void subscribe(
            String event,
            Consumer<EventPayload> listener
    ) {
        listeners.computeIfAbsent(
                event, key -> new ArrayList<>()
        ).add(listener);
    }

    public static void unsubscribe(
            String event,
            Consumer<EventPayload> listener
    ) {
        List<Consumer<EventPayload>> registered = listeners.get(event);

        if (registered != null) {
            registered.remove(listener);

            if (registered.isEmpty()) {
                listeners.remove(event);
            }
        }
    }

    public static void publish(String event, EventPayload payload) {
        Objects.requireNonNull(event, "event");

        List<Consumer<EventPayload>> registered =
                listeners.get(event);

        if (registered == null) {
            return;
        }

        // Snapshot allows listeners to unsubscribe while handling.
        for (Consumer<EventPayload> listener : List.copyOf(registered)) {
            dispatch(listener, payload);
        }
    }

    private static void dispatch(
            Consumer<EventPayload> listener,
            EventPayload payload
    ) {
        listener.accept(payload);
    }

    public static void clear() {
        listeners.clear();
    }
}
