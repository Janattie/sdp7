import java.util.ArrayList;

// WeatherData is the concrete implementation of the Subject interface.
// It stores weather measurements and notifies all observers when data changes.
public class WeatherData implements Subject {
    private ArrayList<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        observers = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        // Notify each observer about the new weather measurements
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    // Called whenever new weather data is received
    public void measurementsChanged() {
        notifyObservers();
    }

    // Update weather data and notify observers
    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    // Getter methods (optional)
    public float getTemperature() { return temperature; }
    public float getHumidity() { return humidity; }
    public float getPressure() { return pressure; }
}
