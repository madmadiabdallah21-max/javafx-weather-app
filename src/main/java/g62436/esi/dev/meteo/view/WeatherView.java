package g62436.esi.dev.meteo.view;

import g62436.esi.dev.meteo.model.WeatherObject;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.File;

/**
 * The {@code WeatherView} class represents the view component responsible
 * for displaying weather information, including locality, temperature, and
 * weather icon. It is a part of the user interface for showing the weather
 * data in a graphical format.
 * <p>
 * This class contains methods to update the labels with weather information,
 * and it displays a weather icon based on the weather code.
 * </p>
 */
public class WeatherView extends VBox {

    private static final String ICON_PATH = "src/main/resources/images/weather_icons/";
    private static final double ICON_SIZE = 160;

    private final Label nameLabel = new Label();
    private final Label tempMinLabel = new Label();
    private final Label tempMaxLabel = new Label();
    private final ImageView weatherIcon = new ImageView();

    /**
     * Constructs a new {@code WeatherView} and initializes the labels and
     * weather icon image view to display weather data.
     */
    public WeatherView() {
        getStyleClass().add("weather-view");

        nameLabel.getStyleClass().add("city-label");

        weatherIcon.setFitWidth(ICON_SIZE);
        weatherIcon.setFitHeight(ICON_SIZE);
        weatherIcon.setPreserveRatio(true);
        weatherIcon.getStyleClass().add("weather-icon");

        tempMinLabel.getStyleClass().addAll("temp-label", "temp-min");
        tempMaxLabel.getStyleClass().addAll("temp-label", "temp-max");

        HBox temps = new HBox(24, tempMinLabel, tempMaxLabel);
        temps.setAlignment(Pos.CENTER);

        setAlignment(Pos.CENTER);
        setSpacing(16);
        setPadding(new Insets(24));
        getChildren().addAll(nameLabel, weatherIcon, temps);
    }

    /**
     * Sets the weather information in the view, including locality, minimum
     * temperature, maximum temperature, and weather icon based on the provided
     * {@link WeatherObject}.
     *
     * @param weather the {@link WeatherObject} containing the weather data.
     */
    public void setWeather(WeatherObject weather) {
        setName(weather.locality());
        setTempMin(weather.tempMin());
        setTempMax(weather.tempMax());
        setWeatherIcon(weather.weatherCode());
    }

    /**
     * Updates the displayed locality name in the view.
     *
     * @param name the name of the locality to be displayed.
     */
    public void setName(String name) {
        this.nameLabel.setText(name);
    }

    /**
     * Updates the displayed maximum temperature in the view.
     *
     * @param tempMax the maximum temperature to be displayed in degrees Celsius.
     */
    public void setTempMax(double tempMax) {
        this.tempMaxLabel.setText("↑ " + tempMax + " °C");
    }

    /**
     * Updates the displayed minimum temperature in the view.
     *
     * @param tempMin the minimum temperature to be displayed in degrees Celsius.
     */
    public void setTempMin(double tempMin) {
        this.tempMinLabel.setText("↓ " + tempMin + " °C");
    }

    /**
     * Loads and displays the weather icon corresponding to the given weather code.
     *
     * @param weatherCode the weather code for which the icon is to be shown.
     */
    public void setWeatherIcon(int weatherCode) {
        weatherIcon.setImage(getImage(weatherCode));
    }

    /**
     * Returns the image corresponding to the weather code.
     * This method loads the weather icon image based on the weather code
     * from the resources directory. If the specific icon file does not exist,
     * a generic default icon is used instead so the UI never breaks.
     *
     * @param weatherCode the weather code for which the icon is to be fetched.
     * @return the {@link Image} corresponding to the weather code.
     */
    public Image getImage(int weatherCode) {
        File file = new File(ICON_PATH + weatherCode + ".png");
        if (!file.exists()) {
            file = new File(ICON_PATH + "default.png");
        }
        return new Image(file.toURI().toString());
    }
}