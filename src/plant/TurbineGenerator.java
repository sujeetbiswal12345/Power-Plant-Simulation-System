package plant;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

public class TurbineGenerator extends Unit {
    private double rpm;
    private double powerMW;
    private final Random rand = new Random();

    // Configuration properties for safety thresholds
    private final double minRpm;
    private final double maxRpm;
    private final double minPower;

    public TurbineGenerator() {
        super("Turbine & Generator");
        
        // Load thresholds from the config file
        Properties props = new Properties();
        try (FileReader reader = new FileReader("config.properties")) {
            props.load(reader);
        } catch (IOException e) {
            // Print an error if the config file is not found
            System.err.println("Error reading config file for TurbineGenerator: " + e.getMessage());
        }
        
        // Assign the loaded values, with defaults in case they are missing
        this.minRpm = Double.parseDouble(props.getProperty("turbine.min_rpm", "2950"));
        this.maxRpm = Double.parseDouble(props.getProperty("turbine.max_rpm", "3050"));
        this.minPower = Double.parseDouble(props.getProperty("turbine.min_power", "460.0"));
    }

    @Override
    protected void updateParameters() {
        // Simulate realistic parameter fluctuations
        rpm = 2900 + rand.nextDouble() * 200;     // Normal range ~3000 rpm
        powerMW = 450 + rand.nextDouble() * 50;  // Normal range 450–500 MW
    }

    @Override
    public String getStatus() {
        return name + " | RPM: " + String.format("%.0f", rpm) +
               " | Power Output: " + String.format("%.1f", powerMW) + " MW";
    }

    @Override
    protected boolean checkCritical() {
        // Check if current parameters are outside the safe limits loaded from the config
        return rpm < minRpm || rpm > maxRpm || powerMW < minPower;
    }
}