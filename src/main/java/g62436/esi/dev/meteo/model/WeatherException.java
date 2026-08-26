package g62436.esi.dev.meteo.model;

/**
 * The {@code WeatherException} class is a custom exception that is thrown
 * when an error occurs while fetching or processing weather data in the
 * application.
 * <p>
 * This class extends {@link RuntimeException} and provides a constructor
 * to pass an error message indicating the specific cause of the exception.
 * </p>
 */
public class WeatherException extends RuntimeException {

    /**
     * Constructs a new {@code WeatherException} with the specified detail message.
     *
     * @param message the detail message which provides more information about the exception.
     */
    public WeatherException(String message) {
        super(message);
    }
}
