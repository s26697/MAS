package Services;

import Enums.Posada;
import Enums.TypOsoby;
import Model.Adres;
import Model.Personel.Osoba;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import java.util.EnumSet;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Serwis odpowiedzialny za wyświetlanie formularza tworzenia nowej osoby (gracza, pracownika, itd.).
 * Formularz uwzględnia różne role w zależności od typu osoby .
 */
public class OsobaFormularzService {

/**
 * Wyświetla interaktywny formularz do utworzenia nowej osoby (gracza, pracownika itp.).
 * Formularz dynamicznie dostosowuje się do typu osoby: np. tylko pracownicy mogą mieć przypisane posady,
 * a tylko gracze mają pole "nick".
 */
    public static Optional<Osoba> otworzFormularzNowejOsoby() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Nowa osoba");

        dialog.setResizable(true);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        ChoiceBox<TypOsoby> typChoice = new ChoiceBox<>();
        typChoice.getItems().addAll(TypOsoby.values());

        TextField imieField = new TextField();
        TextField wiekField = new TextField();
        TextField nickField = new TextField();
        TextField miasto = new TextField();
        TextField ulica = new TextField();
        TextField kod = new TextField();
        TextField tel = new TextField();

        CheckBox trener = new CheckBox("Trener");
        CheckBox sekretarz = new CheckBox("Sekretarz");
        CheckBox pomocTechniczna = new CheckBox("PomocTechniczna");
        CheckBox osobaSprzatajaca = new CheckBox("OsobaSprzatajaca");
        CheckBox monter = new CheckBox("Monter");
        VBox posadyBox = new VBox(trener, sekretarz, pomocTechniczna, osobaSprzatajaca, monter);

        grid.addRow(0, new Label("Typ osoby:"), typChoice);
        grid.addRow(1, new Label("Imię:"), imieField);
        grid.addRow(2, new Label("Wiek:"), wiekField);
        grid.addRow(4, new Label("Nick:"), nickField);
        grid.addRow(5, new Label("Miasto:"), miasto);
        grid.addRow(6, new Label("Ulica:"), ulica);
        grid.addRow(7, new Label("Kod pocztowy:"), kod);
        grid.addRow(8, new Label("Telefon:"), tel);
        grid.addRow(9, new Label("Posady:"), posadyBox);

        typChoice.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            boolean isPrac = newVal == TypOsoby.PRACOWNIK || newVal == TypOsoby.PRACUJACY_GRACZ;
            posadyBox.setVisible(isPrac);
            posadyBox.setManaged(isPrac);

            boolean isNick = newVal != TypOsoby.PRACOWNIK;
            nickField.setVisible(isNick);
            nickField.setManaged(isNick);

            dialog.getDialogPane().getScene().getWindow().sizeToScene();
        });
        typChoice.getSelectionModel().selectFirst();

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        AtomicReference<Osoba> wynik = new AtomicReference<>(null);

        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                try {
                    String imie = imieField.getText();
                    int wiek = Integer.parseInt(wiekField.getText());
                    String nick = nickField.getText();
                    Adres adres = new Adres(miasto.getText(), ulica.getText(), kod.getText(), tel.getText());

                    EnumSet<Posada> posady = EnumSet.noneOf(Posada.class);
                    if (trener.isSelected()) posady.add(Posada.Trener);
                    if (sekretarz.isSelected()) posady.add(Posada.Sekretarz);
                    if (pomocTechniczna.isSelected()) posady.add(Posada.PomocTechniczna);
                    if (osobaSprzatajaca.isSelected()) posady.add(Posada.OsobaSprzątająca);
                    if (monter.isSelected()) posady.add(Posada.Monter);

                    TypOsoby typ = typChoice.getValue();
                    Osoba nowa = OsobaFactory.utworzOsobe(typ, imie, wiek, adres, nick, posady);
                    wynik.set(nowa);
                } catch (Exception e) {
                    new Alert(Alert.AlertType.ERROR, "Błąd: " + e.getMessage()).showAndWait();
                }
            }
        });

        return Optional.ofNullable(wynik.get());
    }
}
