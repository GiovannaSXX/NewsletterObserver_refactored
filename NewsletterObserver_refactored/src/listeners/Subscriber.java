package listeners;

/**
 * Subscriber interface for newsletter events.
 */
public interface Subscriber {
    /**
     * Called when a newsletter event occurs.
     * @param eventType "publish" or "open"
     * @param message payload (e.g., subject + body or tracking id)
     */
    void update(String eventType, String message);
}
