package plant;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

public class WaterTreatment extends Unit {
    private double waterFlow;
    private double condenserTemp;
    private final Random rand = new Random();

    // Configuration properties for safety thresholds
    private final double minWaterFlow;
    private final double maxCondenserTemp;

    public WaterTreatment() {
        super("Water Treatment & Condenser");

        // Load thresholds from the config file
        Properties props = new Properties();
        try (FileReader reader = new FileReader("config.properties")) {
            props.load(reader);
        } catch (IOException e) {
            System.err.println("Error reading config file for WaterTreatment: " + e.getMessage());
        }

        // Assign the loaded values, with defaults in case they are missing
        this.minWaterFlow = Double.parseDouble(props.getProperty("watertreatment.min_flow", "850.0"));
        this.maxCondenserTemp = Double.parseDouble(props.getProperty("watertreatment.max_temp", "33.0"));
    }

    @Override
    protected void updateParameters() {
        // Simulate realistic parameter fluctuations
        waterFlow = 800 + rand.nextDouble() * 200;   // Normal range 800–1000 m³/hr
        condenserTemp = 25 + rand.nextDouble() * 10; // Normal range 25–35 °C
    }

    @Override
    public String getStatus() {
        return name + " | Flow: " + String.format("%.1f", waterFlow) +
               " m³/hr | Condenser Temp: " + String.format("%.1f", condenserTemp) + " °C";
    }

    @Override
    protected boolean checkCritical() {
        // Check if the flow is too low or the temperature is too high
        return waterFlow < minWaterFlow || condenserTemp > maxCondenserTemp;
    }
}