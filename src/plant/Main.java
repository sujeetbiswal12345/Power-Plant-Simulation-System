package plant;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // A dedicated thread pool to manage our units
        ExecutorService executor = Executors.newCachedThreadPool();
        AlertListener alertListener = new AlertListener();

        List<Unit> units = new ArrayList<>();
        units.add(new Boiler());
        units.add(new CHP());
        units.add(new TurbineGenerator());
        // ... (Remember to refactor other units similarly)

        // Register the listener and start each unit on its own thread
        for (Unit unit : units) {
            unit.addListener(alertListener);
            executor.submit(unit);
        }

        // --- Interactive Console UI ---
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Power Plant Live Dashboard (type 'exit' to quit) ===");
                // Use Java Streams to elegantly get the status of all units
                units.forEach(unit -> System.out.println(unit.getStatus()));

                System.out.print("Enter command: ");
                String command = scanner.nextLine();
                if ("exit".equalsIgnoreCase(command)) {
                    break;
                }
            }
        } finally {
            // Graceful shutdown of all unit threads
            System.out.println("Shutting down plant operations...");
            executor.shutdownNow();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    System.err.println("Executor did not terminate in the specified time.");
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
            }
            System.out.println("Shutdown complete.");
        }
    }
}