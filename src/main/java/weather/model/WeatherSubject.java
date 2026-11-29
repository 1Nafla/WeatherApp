package weather.model;

/**
 * Subject interface of the Observer design pattern.
 *
 * A Subject keeps a list of registered observers and notifies them
 * whenever its state changes. In this application the Model is the Subject
 * and the View is an Observer, so the Model can update the View without
 * knowing any concrete View class (loose coupling).
 *
 * Notification itself is not part of this interface: only the Subject
 * decides when its state has changed, so clients (the Controller or the
 * View) cannot trigger notifications for a change that never happened.
 */
public interface WeatherSubject {

    /**
     * Registers an observer to receive future notifications.
     * Registering the same observer twice has no extra effect.
     *
     * @param observer the observer to register; null is ignored
     */
    void addObserver(WeatherObserver observer);

    /**
     * Unregisters an observer so it no longer receives notifications.
     * Removing an observer that is not registered has no effect.
     *
     * @param observer the observer to remove
     */
    void removeObserver(WeatherObserver observer);
}

