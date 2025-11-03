package listeners;

import java.io.File;
import java.io.FileWriter;

/**
 * A simple subscriber that writes events to a log file (simulated).
 */
public class LogSubscriber implements Subscriber {
    private File log;

    public LogSubscriber(String fileName) {
        this.log = new File(fileName);
    }

    @Override
    public void update(String eventType, String message) {
        String line = String.format("[%s] %s\n", eventType.toUpperCase(), message);
        // For simplicity, print and append to log file.
        System.out.println("[Log] " + line.trim());
        try (FileWriter fw = new FileWriter(log, true)) {
            fw.write(line);
        } catch (Exception e) {
            System.out.println("Failed to write log: " + e.getMessage());
        }
    }
}
