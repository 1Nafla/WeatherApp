package weather.controller;

import weather.model.WeatherModelApi;

/**
 * Handles user actions and validates user input.
 * Connects the View to the Model without containing UI logic.
 *
 * The Controller depends only on the WeatherModelApi interface, not on a
 * concrete Model class, so it can be tested with a fake Model and the Model
 * implementation can change without changing the Controller.
 */
public class WeatherController {

    private final WeatherModelApi model;

    /**
     * Creates a Controller connected to a Model implementation.
     *
     * @param model the Model that receives user requests; must not be null
     * @throws IllegalArgumentException if model is null
     */
    public WeatherController(WeatherModelApi model) {
        if (model == null) {
            throw new IllegalArgumentException("Model cannot be null");
        }

        this.model = model;
    }

    /**
     * Validates a city name and forwards the search to the Model.
     * Leading and trailing spaces are removed before the search.
     * The search result (or an error) reaches the View through the
     * Observer notifications sent by the Model, not through this method.
     *
     * @param cityName the city entered by the user; may be null or blank
     * @return true if the input was valid and the search was sent to the
     *         Model; false if cityName is null or blank, in which case the
     *         Model is not called
     */
    public boolean handleSearch(String cityName) {
        if (cityName == null || cityName.trim().isEmpty()) {
            return false;
        }

        model.searchCity(cityName.trim());
        return true;
    }

    /**
     * Requests the Model to refresh the current city.
     * If no city has been selected yet, the Model reports this to its
     * observers as an error.
     */
    public void handleRefresh() {
        model.refreshCurrentCity();
    }
}