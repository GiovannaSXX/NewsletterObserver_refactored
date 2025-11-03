package publisher;

import listeners.Subscriber;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages newsletter-related events and subscribers.
 */
public class NotificationManager {
    Map<String, List<Subscriber>> subscribers = new HashMap<>();

    public NotificationManager(String... events) {
        for (String e : events) {
            subscribers.put(e, new ArrayList<>());
        }
    }

    public void subscribe(String eventType, Subscriber subscriber) {
        List<Subscriber> users = subscribers.get(eventType);
        if (users != null) {
            users.add(subscriber);
        }
    }

    public void unsubscribe(String eventType, Subscriber subscriber) {
        List<Subscriber> users = subscribers.get(eventType);
        if (users != null) {
            users.remove(subscriber);
        }
    }

    public void notify(String eventType, String message) {
        List<Subscriber> users = subscribers.get(eventType);
        if (users == null) return;
        for (Subscriber s : users) {
            s.update(eventType, message);
        }
    }
}
