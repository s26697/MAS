package Services;

import Model.Personel.Zespół;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Serwis odpowiedzialny za wyświetlanie formularza tworzenia nowego kontraktu.
 * Formularz pozwala na wybranie zespołu, podanie wynagrodzenia i daty zakończenia kontraktu.
 */
public class KontraktFormularzService {

    /**
     * Otwiera formularz dialogowy umożliwiający wprowadzenie danych nowego kontraktu.
     * Formularz wymaga wyboru zespołu, podania wynagrodzenia oraz daty zakończenia kontraktu.
     */
    public static Optional<KontraktData> otworzFormularzKontraktu(ObservableList<Zespół> zespoly) {
        Dialog<KontraktData> dialog = new Dialog<>();
        dialog.setTitle("Nowy kontrakt");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        ChoiceBox<Zespół> zespolChoice = new ChoiceBox<>(zespoly);
        TextField wynagrodzenie = new TextField();
        DatePicker dataZakonczenia = new DatePicker();

        grid.addRow(0, new Label("Zespół:"), zespolChoice);
        grid.addRow(1, new Label("Wynagrodzenie:"), wynagrodzenie);
        grid.addRow(2, new Label("Data końca:"), dataZakonczenia);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == ButtonType.OK) {
                try {
                    Zespół zesp = zespolChoice.getValue();
                    float wyn = Float.parseFloat(wynagrodzenie.getText());
                    LocalDate koniec = dataZakonczenia.getValue();
                    if (zesp == null || koniec == null) throw new IllegalArgumentException("Niekompletne dane");
                    return new KontraktData(zesp, koniec, wyn);
                } catch (Exception e) {
                    new Alert(Alert.AlertType.ERROR, "Błąd: " + e.getMessage()).showAndWait();
                }
            }
            return null;
        });

        return dialog.showAndWait();
    }

    /**
     * Rekord przechowujący dane kontraktu wprowadzone w formularzu.
     */
    public record KontraktData(Zespół zespół, LocalDate data, float wynagrodzenie) {
    }
}