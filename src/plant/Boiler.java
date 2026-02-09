package plant;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;

public class Boiler extends Unit {
    private double steamTemp;
    private double steamPressure;
    private final Random rand = new Random();

    // Configuration properties
    private final double maxTemp;
    private final double maxPressure;

    public Boiler() {
        super("Boiler");
        Properties props = new Properties();
        try (FileReader reader = new FileReader("config.properties")) {
            props.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.maxTemp = Double.parseDouble(props.getProperty("boiler.max_temp", "540.0"));
        this.maxPressure = Double.parseDouble(props.getProperty("boiler.max_pressure", "175.0"));
    }

    @Override
    protected void updateParameters() {
        steamTemp = 450 + rand.nextDouble() * 100;    // 450–550 °C
        steamPressure = 140 + rand.nextDouble() * 40; // 140–180 bar
    }

    @Override
    public String getStatus() {
        return name + " | Steam Temp: " + String.format("%.1f", steamTemp) +
               " °C | Pressure: " + String.format("%.1f", steamPressure) + " bar";
    }

    @Override
    protected boolean checkCritical() {
        return steamTemp > maxTemp || steamPressure > maxPressure;
    }
}