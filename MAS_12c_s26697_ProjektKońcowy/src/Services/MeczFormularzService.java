package Services;

import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.Optional;

/**
 * Serwis odpowiedzialny za wyświetlanie formularza tworzenia nowego meczu.
 * Formularz pozwala na określenie czy mecz został wygrany oraz wprowadzenie wartości KDA.
 */
public class MeczFormularzService {

    /**
     * Otwiera formularz dialogowy umożliwiający wprowadzenie danych nowego meczu.
     * Formularz zawiera pole do wprowadzenia wartości KDA oraz checkbox oznaczający zwycięstwo.
     */
    public static Optional<MeczData> otworzFormularzMeczu() {
        Dialog<MeczData> dialog = new Dialog<>();
        dialog.setTitle("Nowy Mecz");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        CheckBox wygrana = new CheckBox("Wygrana?");
        TextField kda = new TextField();

        grid.addRow(0, new Label("KDA:"), kda);
        grid.addRow(1, wygrana);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == ButtonType.OK) {
                try {
                    int kdaVal = Integer.parseInt(kda.getText());
                    return new MeczData(wygrana.isSelected(), kdaVal);
                } catch (Exception e) {
                    new Alert(Alert.AlertType.ERROR, "Błąd: " + e.getMessage()).showAndWait();
                }
            }
            return null;
        });

        return dialog.showAndWait();
    }

    /**
     * Rekord przechowujący dane meczu wprowadzone w formularzu.
     */
    public record MeczData(boolean wygrana, int kda) {
    }
}