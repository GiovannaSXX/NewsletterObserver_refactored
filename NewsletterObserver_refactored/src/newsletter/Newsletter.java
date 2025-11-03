package newsletter;

import publisher.NotificationManager;

/**
 * Newsletter entity: subscribers can subscribe to events "publish" and "open".
 */
public class Newsletter {
    public NotificationManager notifications;
    private String subject;
    private String body;
    private String id;

    public Newsletter(String id, String subject, String body) {
        this.id = id;
        this.subject = subject;
        this.body = body;
        this.notifications = new NotificationManager("publish", "open");
    }

    public void publish() {
        String payload = String.format("ID:%s | Subject: %s | Body: %s", id, subject, body);
        notifications.notify("publish", payload);
    }

    /**
     * Simulate a subscriber opening the newsletter; this will notify open-tracking subscribers.
     */
    public void open(String subscriberEmail) {
        String payload = String.format("ID:%s | Opened by: %s", id, subscriberEmail);
        notifications.notify("open", payload);
    }
}
