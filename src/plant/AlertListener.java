package plant;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AlertListener {
    private static final String LOG_FILE = "events.log";
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    public void onCriticalEvent(Unit unit, String message) {
        String logEntry = String.format("[%s] ⚠ ALERT: Unit '%s' reported a critical event: %s\n",
                                        dtf.format(LocalDateTime.now()), unit.getName(), message);
        
        System.out.print(logEntry); // Also print to console
        logToFile(logEntry);
    }

    private void logToFile(String message) {
        try (PrintWriter out = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            out.print(message);
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }
}