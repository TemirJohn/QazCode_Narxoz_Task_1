package org.Temirjohn.Task_7;

import java.util.*;

class Event {
    Long userId;
    EventType eventType;
    long timestamp;

    public Event(Long userId, EventType eventType, long timestamp) {
        this.userId = userId;
        this.eventType = eventType;
        this.timestamp = timestamp;
    }

    public Long getUserId() {
        return userId;
    }

    public EventType getEventType() {
        return eventType;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String toString() {
        return "Event{t=" + timestamp + "}";
    }
}

public class EventAggregator {
    public static void main(String[] args) {
        List<Event> events = Arrays.asList(
                new Event(1L, EventType.LOGIN, 100),
                new Event(2L, EventType.PURCHASE, 500),
                new Event(1L, EventType.LOGIN, 90),
                new Event(1L, EventType.LOGOUT, 200),
                new Event(2L, EventType.PURCHASE, 400),
                new Event(1L, EventType.CLICK, 150)
        );

        Map<Long, Map<EventType, List<Event>>> result = aggregatorEvent(events);

        System.out.println(result);

    }

    public static Map<Long, Map<EventType, List<Event>>> aggregatorEvent(List<Event> events) {
        return events.stream()
                .sorted(Comparator.comparingLong(Event::getTimestamp))
                .collect(
                        HashMap::new,
                        (map, event) -> map
                                .computeIfAbsent(event.getUserId(), k -> new HashMap<>())
                                .computeIfAbsent(event.getEventType(), k -> new ArrayList<>())
                                .add(event),
                        (map1, map2) -> map2.forEach((userId, innerMap) ->
                                innerMap.forEach((type, list) ->
                                            map1.computeIfAbsent(userId, k -> new HashMap<>())
                                                .computeIfAbsent(type, k -> new ArrayList<>())
                                                .addAll(list)
                                        )
                                )
                        );
    }
}