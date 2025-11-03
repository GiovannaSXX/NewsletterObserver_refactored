package newsletter;

import listeners.EmailSubscriber;
import listeners.LogSubscriber;

/**
 * Demo showing a simple newsletter workflow:
 * - create newsletter
 * - subscribers (email + log) subscribe to publish and open events
 * - publish newsletter (simulates sending)
 * - simulate opening by subscribers (tracking)
 */
public class Demo {
    public static void main(String[] args) {
        Newsletter newsletter = new Newsletter("n-001", "Monthly Updates", "Hello! These are our updates for this month.");

        // Subscribers
        newsletter.notifications.subscribe("publish", new EmailSubscriber("alice@example.com"));
        newsletter.notifications.subscribe("publish", new EmailSubscriber("bob@example.com"));
        newsletter.notifications.subscribe("open", new LogSubscriber("newsletter_opens.log"));

        // Publish the newsletter (sends emails)
        newsletter.publish();

        // Simulate opens
        newsletter.open("alice@example.com");
        newsletter.open("bob@example.com");
    }
}
