package g62436.esi.dev.meteo.model;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

/**
 * The {@code WeatherApi} class provides functionality to fetch weather data
 * from an external weather API based on a given location and date. It retrieves
 * location coordinates using OpenStreetMap's Nominatim API and fetches weather
 * information from Open-Meteo API. It parses the returned data and returns it as a {@link WeatherObject}.
 * <p>
 * This class is used by the {@link Model} to get the weather data for a specific address and date.
 * </p>
 */
public class WeatherApi {

    /**
     * Fetches the weather data for a given location and date.
     * It first fetches the latitude and longitude of the location,
     * then retrieves the weather data from the Open-Meteo API.
     *
     * @param address the location for which weather data is to be fetched.
     * @param date    the date for which weather data is required.
     * @return a {@link WeatherObject} containing the weather information.
     * @throws WeatherException if there is an error fetching the weather data.
     */
    static WeatherObject fetch(String address, LocalDate date) throws WeatherException {
        try {
            // Fetching the location data and parsing it
            String locationData = getLocation(address);
            String[] latLon = parseLocation(locationData);

            // Fetching the weather data and parsing it into a WeatherObject
            String weatherData = getWeather(latLon[0], latLon[1], date);
            return parseWeatherData(weatherData, address, date);

        } catch (Exception e) {
            throw new WeatherException("Error fetching weather data: " + e.getMessage());
        }
    }

    /**
     * Fetches location data from the Nominatim API based on the given location string.
     *
     * @param location the location to search for.
     * @return a JSON string containing the location data.
     * @throws Exception if there is an error fetching the location data.
     */
    private static String getLocation(String location) throws Exception {
        URL url = new URL(
                "https://nominatim.openstreetmap.org/search?q="
                        + location.replace(" ", "+")
                        + "&format=jsonv2"
        );

        URLConnection connection = url.openConnection();

        connection.setRequestProperty(
                "User-Agent",
                "MeteoApp/1.0 (contact: abdallahmadmadi@gmail.com)"
        );

        connection.connect();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
        );

        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        reader.close();

        return sb.toString();
    }

    /**
     * Parses the location data to extract the latitude and longitude.
     *
     * @param locationData the JSON string containing the location data.
     * @return a string array where the first element is the latitude and the second is the longitude.
     * @throws WeatherException if no valid location is found.
     */
    private static String[] parseLocation(String locationData) throws WeatherException {
        Object objLoc = JSONValue.parse(locationData);
        if (objLoc instanceof JSONArray jsonArray && !jsonArray.isEmpty()) {
            JSONObject jsonObject = (JSONObject) jsonArray.get(0);
            return new String[]{(String) jsonObject.get("lat"), (String) jsonObject.get("lon")};
        } else {
            throw new WeatherException("Location not found");
        }
    }

    /**
     * Fetches the weather data for the specified latitude, longitude, and date from the Open-Meteo API.
     *
     * @param lat   the latitude of the location.
     * @param lon   the longitude of the location.
     * @param date  the date for which the weather data is required.
     * @return a JSON string containing the weather data.
     * @throws Exception if there is an error fetching the weather data.
     */
    private static String getWeather(String lat, String lon, LocalDate date) throws Exception {
        URLConnection connection = new URL("https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lon + "&current=temperature_2m&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=Europe%2FBerlin&start_date=" + date + "&end_date=" + date).openConnection();
        connection.connect();
        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));

        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        return sb.toString();
    }

    /**
     * Parses the weather data JSON and returns a {@link WeatherObject} containing the relevant weather information.
     *
     * @param weatherData the JSON string containing the weather data.
     * @param locality    the location for which the weather data is fetched.
     * @param date        the date for which the weather data is fetched.
     * @return a {@link WeatherObject} containing the parsed weather information.
     * @throws WeatherException if the weather data is not found or cannot be parsed.
     */
    private static WeatherObject parseWeatherData(String weatherData, String locality, LocalDate date) {
        Object objTemp = JSONValue.parse(weatherData);
        if (objTemp instanceof JSONObject jsonObject) {
            JSONObject dailyObject = (JSONObject) jsonObject.get("daily");
            if (dailyObject != null) {
                JSONArray maxTemps = (JSONArray) dailyObject.get("temperature_2m_max");
                JSONArray minTemps = (JSONArray) dailyObject.get("temperature_2m_min");
                JSONArray weatherCodes = (JSONArray) dailyObject.get("weather_code");

                if (maxTemps != null && minTemps != null && weatherCodes != null && !maxTemps.isEmpty() && !minTemps.isEmpty()) {
                    double tempMax = Double.parseDouble(maxTemps.get(0).toString());
                    double tempMin = Double.parseDouble(minTemps.get(0).toString());
                    int weatherCode = Integer.parseInt(weatherCodes.get(0).toString());

                    return new WeatherObject(locality, date, weatherCode, tempMin, tempMax);
                }
            }
        }
        throw new WeatherException("Weather data not found");
    }
}
