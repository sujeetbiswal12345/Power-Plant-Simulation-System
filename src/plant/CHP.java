package plant;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

public class CHP extends Unit {
    private double coalFeedRate; // tons/hour
    private boolean conveyorRunning;
    private final Random rand = new Random();

    // Configuration property for the safety threshold
    private final double minCoalFeed;

    public CHP() {
        super("Coal Handling Plant");

        // Load threshold from the config file
        Properties props = new Properties();
        try (FileReader reader = new FileReader("config.properties")) {
            props.load(reader);
        } catch (IOException e) {
            System.err.println("Error reading config file for CHP: " + e.getMessage());
        }

        // Assign the loaded value, with a default in case it's missing
        this.minCoalFeed = Double.parseDouble(props.getProperty("chp.min_coal_feed", "85.0"));
    }

    @Override
    protected void updateParameters() {
        // Simulate realistic parameter fluctuations
        coalFeedRate = 80 + rand.nextDouble() * 40; // Normal range 80–120 TPH
        conveyorRunning = rand.nextDouble() > 0.1; // 90% chance the conveyor is running
    }

    @Override
    public String getStatus() {
        return name + " | Coal Feed: " + String.format("%.1f", coalFeedRate) +
               " TPH | Conveyor: " + (conveyorRunning ? "ON" : "OFF");
    }

    @Override
    protected boolean checkCritical() {
        // Check if the conveyor is off or the feed rate is too low
        return !conveyorRunning || coalFeedRate < minCoalFeed;
    }
}