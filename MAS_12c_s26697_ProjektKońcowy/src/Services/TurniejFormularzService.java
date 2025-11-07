package Services;

import Model.Turniej.Turniej;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;

/**
 * Klasa serwisowa odpowiedzialna za wyświetlenie formularza wyboru turnieju.
 * Umożliwia użytkownikowi wybór jednego z dostępnych turniejów z listy.
 */
public class TurniejFormularzService {

    /**
     * Wyświetla okno dialogowe z listą dostępnych turniejów do wyboru.
     * Użytkownik może zaznaczyć jeden turniej z listy
     */
    public static Optional<Turniej> wybierzTurniej(ObservableList<Turniej> lista) {
        Dialog<Turniej> dialog = new Dialog<>();
        dialog.setTitle("Wybierz Turniej");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        ChoiceBox<Turniej> turniejChoice = new ChoiceBox<>(lista);
        turniejChoice.setItems(lista);
        grid.addRow(0, new Label("Turniej:"), turniejChoice);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == ButtonType.OK && turniejChoice.getValue() != null) {
                return turniejChoice.getValue();
            }
            return null;
        });

        return dialog.showAndWait();
    }
}