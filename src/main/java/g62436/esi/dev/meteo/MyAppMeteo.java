package g62436.esi.dev.meteo;

import g62436.esi.dev.meteo.controller.Controller;
import g62436.esi.dev.meteo.model.Model;
import g62436.esi.dev.meteo.view.ConsoleWeatherView;
import g62436.esi.dev.meteo.view.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * The {@code MyAppMeteo} class is the entry point for the Meteo application.
 * It extends the {@link Application} class and is responsible for setting
 * up the user interface and initializing the application components.
 * <p>
 * The application follows the MVC (Model-View-Controller) pattern:
 * <ul>
 *     <li>{@link Model} - Handles the data and business logic related to weather information.</li>
 *     <li>{@link MainView} - The main graphical user interface (GUI) for displaying weather information.</li>
 *     <li>{@link Controller} - Connects the {@link Model} and the {@link MainView}, managing interactions between them.</li>
 * </ul>
 * </p>
 * This class also sets up a {@link ConsoleWeatherView} to display weather information in the console.
 */
public class MyAppMeteo extends Application {

    /**
     * The main entry point for launching the application.
     *
     * @param args the command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * The start method is called by the JavaFX runtime when the application is launched.
     * It sets up the MVC components (Model, View, Controller) and initializes the primary stage.
     * <p>
     * It creates the {@link Model}, {@link MainView}, and {@link Controller} instances,
     * then sets the controller for the main view. The primary stage is displayed with
     * the weather UI, and a console view is registered to display weather data in the terminal.
     * </p>
     *
     * @param primaryStage the primary stage for the application.
     */
    @Override
    public void start(Stage primaryStage) {
        Model model = new Model();
        MainView mainView = new MainView(primaryStage);
        Controller controller = new Controller(model, mainView);
        mainView.setController(controller);
        primaryStage.show();

        ConsoleWeatherView consoleView = new ConsoleWeatherView();
        model.register(consoleView);
    }
}
