// The Subject interface represents the object being observed.
// It allows observers to register, remove, and be notified of updates.
public interface Subject {
    // Register a new observer
    void addObserver(Observer observer);

    // Remove an existing observer
    void removeObserver(Observer observer);

    // Notify all registered observers about state changes
    void notifyObservers();
}