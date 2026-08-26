package g62436.esi.dev.meteo.controller;

import g62436.esi.dev.meteo.model.Model;
import g62436.esi.dev.meteo.model.WeatherObject;
import g62436.esi.dev.meteo.view.MainView;

import java.time.LocalDate;

/**
 * The {@code Controller} class handles the interactions between the {@link Model} and {@link MainView}.
 * It acts as the intermediary, receiving user actions, fetching data from the model, and updating the view.
 * The controller is responsible for managing the flow of data and ensuring the correct response is displayed.
 */
public class Controller {
    private final Model model;
    private final MainView view;

    /**
     * Constructs a new {@code Controller} that connects the provided {@link Model} and {@link MainView}.
     * It also registers the view with the model, allowing the view to be updated when the model changes.
     *
     * @param model the model responsible for handling the weather data.
     * @param view  the view responsible for displaying the data to the user.
     */
    public Controller(Model model, MainView view) {
        this.model = model;
        this.view = view;
        model.register(view);
    }

    /**
     * Handles the action to fetch the weather data for the specified address and date.
     * The method requests the model to fetch the weather information and passes the address and date.
     * If the data retrieval is successful, the view will be updated accordingly.
     * If an error occurs during the fetch, an error message is displayed in the view.
     *
     * @param address the address for which the weather data is to be fetched.
     * @param date    the date for which the weather data is to be fetched.
     */
    public void actionFetch(String address, LocalDate date) {
        try {
            model.fetchWeather(address, date);
            // view.update(weather); // This could be called if the model provides updated weather data.
        } catch (Exception e) {
            view.showError(e.getMessage());
        }
    }
}
