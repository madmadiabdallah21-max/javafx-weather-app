package g62436.esi.dev.meteo.view;

import g62436.esi.dev.meteo.controller.Controller;
import g62436.esi.dev.meteo.model.WeatherObject;
import g62436.esi.dev.meteo.util.Observer;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * The {@code MainView} class represents the main user interface of the weather
 * application. It is responsible for displaying the input view where the user
 * can provide location and date, as well as the weather view where the results
 * will be displayed.
 * <p>
 * This class also serves as an observer that listens to weather updates and
 * shows them in the user interface. It interacts with the controller to fetch
 * the weather data based on user input.
 * </p>
 */
public class MainView implements Observer {
    private final Stage stage;
    private final InputView inputView;
    private final WeatherView weatherView;
    private Controller controller;

    /**
     * Constructs a new {@code MainView} with the specified {@code Stage}.
     * It initializes the input and weather views, arranges them in a {@link BorderPane},
     * and sets up the scene for the stage.
     *
     * @param stage the primary stage for the application.
     */
    public MainView(Stage stage) {
        this.stage = stage;
        inputView = new InputView();
        weatherView = new WeatherView();

        BorderPane root = new BorderPane();
        root.setBottom(inputView);
        root.setCenter(weatherView);

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(getClass().getResource("/styles/weather.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Météo Application");
    }

    /**
     * Sets the {@code Controller} for the view and sets up the action for the
     * search button.
     *
     * @param controller the controller to be set for handling actions.
     */
    public void setController(Controller controller) {
        this.controller = controller;
        inputView.setOnAction(() -> controller.actionFetch(inputView.getText(), inputView.getDate()));
    }

    /**
     * Displays an error message in an alert dialog.
     *
     * @param message the error message to be shown.
     */
    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }

    /**
     * Receives updates from the observer pattern and updates the weather view
     * with the provided weather data.
     *
     * @param param the object containing the weather data, which is expected
     *              to be an instance of {@link WeatherObject}.
     */
    @Override
    public void update(Object param) {
        WeatherObject values = (WeatherObject) param;
        weatherView.setWeather(values);
    }
}