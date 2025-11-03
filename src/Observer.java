// The Observer interface defines the update() method.
// All observers must implement this method to receive updates from the Subject.
public interface Observer {
    // Called whenever the Subject's state changes
    void update(float temperature, float humidity, float pressure);
}
