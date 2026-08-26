package g62436.esi.dev.meteo.model;

import g62436.esi.dev.meteo.util.Observable;
import g62436.esi.dev.meteo.util.Observer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The {@code Model} class is responsible for managing weather data. It fetches and stores weather information,
 * and notifies the registered observers whenever new data is available. It also manages a cache of previously
 * fetched weather data to avoid redundant requests.
 * <p>
 * This class implements the {@link Observable} interface, allowing it to notify observers about changes in the
 * weather data. Observers can register to receive updates when new data is fetched.
 * </p>
 */
public class Model implements Observable {
    private final Map<String, WeatherObject> cache = new HashMap<>();
    private List<Observer> observers;
    private WeatherObject wo;

    /**
     * Constructs a new {@code Model} instance with an empty observer list and cache.
     */
    public Model() {
        this.observers = new ArrayList<>();
    }

    /**
     * Retrieves the cached weather data for a given address and date.
     *
     * @param address the address for which the weather data is requested.
     * @param date    the date for which the weather data is requested.
     * @return the cached weather data, or {@code null} if no data is available in the cache.
     */
    public WeatherObject getData(String address, LocalDate date)  {
        String key = address + date.toString();
        return cache.get(key);
    }

    /**
     * Fetches the weather data for the specified address and date. If the data is already cached, it retrieves
     * the data from the cache. Otherwise, it fetches the data from the {@link WeatherApi} and stores it in the cache.
     * Once the data is fetched, all registered observers are notified.
     *
     * @param address the address for which the weather data is to be fetched.
     * @param date    the date for which the weather data is to be fetched.
     * @throws WeatherException if there is an issue fetching the weather data.
     */
    public void fetchWeather(String address, LocalDate date) throws WeatherException {
        String key = address + date.toString();

        if (cache.containsKey(key)) {
            wo = cache.get(key);
        } else {
            wo = WeatherApi.fetch(address, date);
            cache.put(key, wo);
        }
        notifyObservers();
    }

    /**
     * Registers an observer to receive notifications when the weather data is updated.
     *
     * @param o the observer to be registered.
     */
    @Override
    public void register(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    /**
     * Unregisters an observer so that it no longer receives notifications.
     *
     * @param o the observer to be unregistered.
     */
    @Override
    public void unregister(Observer o) {
        observers.remove(o);
    }

    /**
     * Notifies all registered observers with the updated weather data.
     */
    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(wo);
        }
    }
}
