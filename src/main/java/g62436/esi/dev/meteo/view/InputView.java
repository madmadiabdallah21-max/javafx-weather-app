package g62436.esi.dev.meteo.view;

import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.time.LocalDate;

/**
 * The {@code InputView} class represents a user interface component that allows
 * users to input a location and date for weather search. It consists of a text
 * field for the location, a date picker for the date, and a search button.
 * <p>
 * This class extends {@link HBox} and provides a simple layout for gathering
 * user input. The user can enter a location in the text field, pick a date from
 * the date picker, and initiate a search by clicking the search button.
 * </p>
 */
public class InputView extends HBox {
    private final TextField textField = new TextField();
    private final DatePicker datePicker = new DatePicker();
    private final Button searchButton = new Button("🔎");

    /**
     * Constructs a new {@code InputView} with the necessary UI components.
     * It sets the preferred width of the text field, arranges the components with
     * spacing, and adds them to the layout.
     */
    public InputView() {
        textField.setPromptText("Entrez une localité...");
        textField.setPrefWidth(780);
        getStyleClass().add("input-bar");
        setSpacing(10);
        setAlignment(javafx.geometry.Pos.CENTER);
        getChildren().addAll(textField, datePicker, searchButton);
    }

    /**
     * Returns the location text entered by the user in the text field.
     *
     * @return the location entered by the user.
     */
    public String getText() {
        return textField.getText();
    }

    /**
     * Returns the date selected by the user in the date picker.
     *
     * @return the date selected by the user.
     */
    public LocalDate getDate() {
        return datePicker.getValue();
    }

    /**
     * Sets an action to be triggered when the search button is clicked.
     *
     * @param action the {@link Runnable} action to be executed when the search
     *               button is clicked.
     */
    public void setOnAction(Runnable action) {
        searchButton.setOnAction(e -> action.run());
    }
}