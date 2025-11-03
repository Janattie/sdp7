// The main class that simulates the weather station.
// It creates WeatherData and several display elements.
public class WeatherStation {
    public static void main(String[] args) {
        // Create the WeatherData (Subject)
        WeatherData weatherData = new WeatherData();

        // Create displays (Observers)
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        // Simulate new weather measurements
        System.out.println("----- First Update -----");
        weatherData.setMeasurements(26.6f, 65f, 30.4f);

        System.out.println("\n----- Second Update -----");
        weatherData.setMeasurements(28.9f, 70f, 29.2f);

        System.out.println("\n----- Third Update -----");
        weatherData.setMeasurements(22.4f, 90f, 29.2f);
    }
}
