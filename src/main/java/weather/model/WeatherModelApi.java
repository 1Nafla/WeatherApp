
package weather.model;

/**
 * Defines the operations available to the Controller and the View.
 * This interface reduces coupling between the Controller and Model.
 *
 * It extends {@link WeatherSubject}, so every Model implementation is also
 * the Subject of the Observer pattern (addObserver / removeObserver).
 */
public interface WeatherModelApi extends WeatherSubject {

    /**
     * Searches for weather information by city name.
     */
    void searchCity(String cityName);

    /**
     * Refreshes the currently selected city's weather.
     */
    void refreshCurrentCity();

    /**
     * Returns the latest successfully selected weather data.
     */
    WeatherData getLatestData();
}