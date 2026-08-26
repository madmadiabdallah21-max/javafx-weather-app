package g62436.esi.dev.meteo.view;

import g62436.esi.dev.meteo.model.WeatherObject;
import g62436.esi.dev.meteo.util.Observer;

/**
 * The {@code ConsoleWeatherView} class is an implementation of the {@link Observer}
 * interface, used for displaying weather information in the console. When the
 * {@link WeatherObject} is updated by an observable model, this class processes
 * the update and outputs the weather data to the console.
 * <p>
 * This class subscribes to the observer model and listens for changes
 * in weather data. When notified, it displays the weather information in a simple
 * format on the console.
 * </p>
 */
public class ConsoleWeatherView implements Observer {

    /**
     * Updates the console view with the new weather data.
     *
     * @param param the updated {@link WeatherObject} containing weather information
     *              (locality, minimum and maximum temperatures).
     */
    @Override
    public void update(Object param) {
        WeatherObject values = (WeatherObject) param;
        System.out.println(values.locality() + " - " + values.tempMin() + " - " + values.tempMax());
    }
}
