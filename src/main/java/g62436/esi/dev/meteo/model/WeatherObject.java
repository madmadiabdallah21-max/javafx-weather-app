package g62436.esi.dev.meteo.model;

import java.time.LocalDate;

/**
 * The {@code WeatherObject} class represents a weather forecast for a
 * specific locality on a given date. It encapsulates the weather code,
 * minimum temperature, and maximum temperature for that particular day.
 * <p>
 * This class is defined as a record in Java, which is a special
 * kind of class in Java that is used to model immutable data with a
 * concise syntax.
 * </p>
 */
public record WeatherObject(String locality, LocalDate date, int weatherCode, double tempMin, double tempMax) {
}
