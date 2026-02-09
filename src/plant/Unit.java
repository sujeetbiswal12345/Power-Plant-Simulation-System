package plant;

import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements Runnable {
    protected String name;
    private List<AlertListener> listeners = new ArrayList<>();
    protected boolean isCritical = false;

    public Unit(String name) {
        this.name = name;
    }
    
    // Abstract methods to be implemented by subclasses
    protected abstract void updateParameters();
    public abstract String getStatus();
    protected abstract boolean checkCritical();

    public void addListener(AlertListener listener) {
        this.listeners.add(listener);
    }

    // Notifies all listeners about a critical event
    protected void notifyListeners(String message) {
        for (AlertListener listener : listeners) {
            listener.onCriticalEvent(this, message);
        }
    }

    // The main logic for each unit's thread
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            updateParameters();
            boolean previouslyCritical = isCritical;
            isCritical = checkCritical();
            
            // If the state just changed to critical, fire an event
            if (isCritical && !previouslyCritical) {
                notifyListeners(getStatus());
            }

            try {
                Thread.sleep(2000); // Simulate updates every 2 seconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore interruption status
            }
        }
    }

    public String getName() {
        return name;
    }
}