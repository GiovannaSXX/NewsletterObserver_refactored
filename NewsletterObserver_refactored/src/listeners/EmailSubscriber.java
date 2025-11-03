package listeners;

public class EmailSubscriber implements Subscriber {
    private String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String eventType, String message) {
        if ("publish".equals(eventType)) {
            // Simulate sending the newsletter by email
            System.out.println("[Email] Sending to " + email + ": " + message);
        } else if ("open".equals(eventType)) {
            System.out.println("[Email] Tracking open for " + email + ": " + message);
        }
    }
}
