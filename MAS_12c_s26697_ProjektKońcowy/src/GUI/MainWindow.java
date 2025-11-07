package GUI;

import Ekstensje.ObjectPlus;
import Enums.Posada;
import Interfaces.IPracownik;
import Model.Personel.*;
import Services.KontraktFormularzService;
import Services.MeczFormularzService;
import Services.OsobaFormularzService;
import Services.TurniejFormularzService;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Klasa `MainWindow` stanowi główne okno aplikacji JavaFX.
 * Umożliwia przeglądanie, dodawanie, edycję i usuwanie obiektów klasy `Osoba`
 * oraz zarządzanie ich powiązaniami (turnieje, mecze, kontrakty, obowiązki).
 */
public class MainWindow extends Application {

    private final MainController controller = new MainController();
    private final TableView<Osoba> tabelaOsob = new TableView<>();
    private final VBox panelSzczegoly = new VBox();

    /**
     * Inicjalizuje i uruchamia interfejs graficzny.
     *
     * @param primaryStage główna scena aplikacji
     */
    @Override
    public void start(Stage primaryStage) {
        tabelaOsob.setItems(controller.getOsoby());
        tabelaOsob.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(tabelaOsob, Priority.ALWAYS);

        TableColumn<Osoba, String> imieCol = new TableColumn<>("Imię");
        imieCol.setCellValueFactory(new PropertyValueFactory<>("imie"));

        TableColumn<Osoba, Integer> wiekCol = new TableColumn<>("Wiek");
        wiekCol.setCellValueFactory(new PropertyValueFactory<>("wiek"));

        TableColumn<Osoba, String> typCol = new TableColumn<>("Typ");
        typCol.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getClass().getSimpleName())
        );

        tabelaOsob.getColumns().addAll(imieCol, wiekCol, typCol);
        tabelaOsob.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> pokazSzczegoly(newVal));

        // Przyciski
        Button dodajBtn = new Button("Dodaj osobe");
        dodajBtn.setOnAction(e ->
                OsobaFormularzService.otworzFormularzNowejOsoby().ifPresent(osoba -> {
                    controller.dodajOsobe(osoba);
                    tabelaOsob.refresh();
                    pokazSzczegoly(osoba);
                })
        );

        Button usunBtn = new Button("Usuń osobe");
        usunBtn.setOnAction(e -> {
            Osoba zaznaczona = tabelaOsob.getSelectionModel().getSelectedItem();
            if (zaznaczona != null) {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                        "Usunąć " + zaznaczona + "?", ButtonType.YES, ButtonType.NO);
                confirm.showAndWait().ifPresent(b -> {
                    if (b == ButtonType.YES) controller.usunOsobe(zaznaczona);
                });
            }
        });

        VBox lewyPanel = new VBox(10, tabelaOsob, dodajBtn, usunBtn);
        lewyPanel.setPadding(new Insets(10));

        panelSzczegoly.setPadding(new Insets(10));
        panelSzczegoly.setSpacing(8);

        HBox root = new HBox(20, lewyPanel, panelSzczegoly);
        HBox.setHgrow(panelSzczegoly, Priority.ALWAYS);
        HBox.setHgrow(lewyPanel, Priority.ALWAYS);
        root.setPadding(new Insets(10));

        primaryStage.setScene(new Scene(root, 1100, 600));
        primaryStage.setTitle("System Zarządzania Osobami");
        primaryStage.show();
    }

    /**
     * Wyświetla szczegóły wybranej osoby, w tym dane podstawowe i relacje (mecze, turnieje, kontrakty, obowiązki).
     *
     * @param osoba obiekt osoby, której dane mają zostać pokazane
     */
    private void pokazSzczegoly(Osoba osoba) {
        panelSzczegoly.getChildren().clear();
        if (osoba == null) return;

        // Lewy panel – dane podstawowe
        VBox daneVBox = new VBox(5);
        daneVBox.getChildren().addAll(
                new Label("ID: " + osoba.getId()),
                new Label("Imię: " + osoba.getImie()), //#TODO dodać adres
                new Label("Wiek: " + osoba.getWiek()),
                new Label("Bilans konta: " + osoba.getBilansKonta()),
                new Label("Przychód: " + osoba.getPrzychod())
        );
        if (osoba instanceof Gracz gracz) {
            daneVBox.getChildren().add(new Label("Nick: " + gracz.getNick()));
        }
        if (osoba instanceof MlodyTalent talent) {
            daneVBox.getChildren().add(new Label("Potencjalny nick: " + talent.getNick()));
        }

        Button edytujBtn = new Button("Modyfikuj dane");
        edytujBtn.setOnAction(e -> OsobaFormularzEdycji(osoba));
        daneVBox.getChildren().add(edytujBtn);


        // Prawy panel – referencje
        VBox refVBox = new VBox(8);

        if (osoba instanceof Gracz gracz) {
            refVBox.getChildren().add(tworzSekcjeListy("Turnieje", gracz.getTurnieje(),
                    () -> TurniejFormularzService.wybierzTurniej(controller.getTurnieje())
                            .ifPresent(t -> {
                                controller.dodajTurniejDoGracza(gracz, t);
                                pokazSzczegoly(gracz);
                            }),
                    t -> {
                        controller.usunTurniej(gracz, t);
                        pokazSzczegoly(gracz);
                    }
            ));

            refVBox.getChildren().add(tworzSekcjeListy("Mecze", gracz.getMecze(),
                    () -> MeczFormularzService.otworzFormularzMeczu()
                            .ifPresent(data -> {
                                controller.dodajMeczDoGracza(gracz, data.wygrana(), data.kda());
                                pokazSzczegoly(gracz);
                            }),
                    m -> {
                        controller.usunMecz(gracz, m);
                        pokazSzczegoly(gracz);
                    }
            ));

            refVBox.getChildren().add(tworzSekcjeListy("Kontrakty", gracz.getKontrakty(),
                    () -> KontraktFormularzService.otworzFormularzKontraktu(controller.getZespoly())
                            .ifPresent(data -> {
                                controller.dodajKontrakt(gracz, data.zespół(), data.data(), data.wynagrodzenie());
                                pokazSzczegoly(gracz);
                            }),
                    k -> {
                        controller.usunKontrakt(gracz, k);
                        pokazSzczegoly(gracz);
                    }
            ));
        }

        if (osoba instanceof IPracownik pracownik) {
            refVBox.getChildren().add(tworzSekcjeListy("Obowiązki", new ArrayList<>(pracownik.getPosadyPracownika()),
                    () -> {
                        ChoiceDialog<Posada> dialog = new ChoiceDialog<>(Posada.Trener, Posada.values());
                        dialog.setHeaderText("Dodaj posadę:");
                        dialog.showAndWait().ifPresent(posada -> {
                            controller.dodajObowiazek(pracownik, posada);
                            pokazSzczegoly((Osoba) pracownik);
                        });
                    },
                    posada -> {
                        controller.usunObowiazek(pracownik, posada);
                        pokazSzczegoly((Osoba) pracownik);
                    }
            ));
        }


        BorderPane zawartosc = new BorderPane();
        zawartosc.setLeft(daneVBox);
        zawartosc.setRight(refVBox);

        BorderPane.setMargin(daneVBox, new Insets(0, 20, 0, 0));
        BorderPane.setMargin(refVBox, new Insets(0, 0, 0, 20));

        panelSzczegoly.getChildren().add(zawartosc);
    }

    /**
     * Tworzy sekcję graficzną z listą danych powiązanych (np. turnieje, mecze, kontrakty, obowiązki).
     *
     * @param tytul nagłówek sekcji
     * @param dane lista obiektów do wyświetlenia
     * @param onDodaj akcja dodająca nowy element
     * @param onUsun akcja usuwająca zaznaczony element
     * @return VBox zawierający gotową sekcję
     * @param <T> typ elementów w liście
     */

    private  <T> VBox tworzSekcjeListy(String tytul, List<T> dane, Runnable onDodaj, Consumer<T> onUsun) {
        VBox sekcja = new VBox(5);
        Label naglowek = new Label(tytul + ":");

        ObservableList<T> items = FXCollections.observableArrayList(dane);
        ListView<T> lista = new ListView<>(items);
        lista.setPrefHeight(100);

        Button dodaj = new Button("Dodaj");
        Button usun = new Button("Usuń");

        dodaj.setOnAction(e -> onDodaj.run());
        usun.setOnAction(e -> {
            T selected = lista.getSelectionModel().getSelectedItem();
            if (selected != null) {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Usunąć?", ButtonType.YES, ButtonType.NO);
                confirm.showAndWait().ifPresent(btn -> {
                    if (btn == ButtonType.YES) {
                        onUsun.accept(selected);
                        items.remove(selected);
                    }
                });
            }
        });

        HBox przyciski = new HBox(5, dodaj, usun);
        sekcja.getChildren().addAll(naglowek, lista, przyciski);
        return sekcja;
    }

    /**
     * Wyświetla formularz edycji danych osoby (imię, wiek, nick).
     *
     * @param osoba obiekt osoby do edycji
     */
    private void OsobaFormularzEdycji(Osoba osoba) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Edytuj dane osoby");
        dialog.setHeaderText("Zmodyfikuj dane podstawowe");

        Label imieLabel = new Label("Imię:");
        TextField imieField = new TextField(osoba.getImie());

        Label wiekLabel = new Label("Wiek:");
        TextField wiekField = new TextField(String.valueOf(osoba.getWiek()));

        Label nickLabel = null;
        TextField nickField = null;
        if (osoba instanceof Gracz gracz) {
            nickLabel = new Label("Nick:");
            nickField = new TextField(gracz.getNick());
        } else if (osoba instanceof MlodyTalent mlodyTalent) {
            nickLabel = new Label("Nick:");
            nickField = new TextField(mlodyTalent.getNick());
        }


        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.add(imieLabel, 0, 0);
        grid.add(imieField, 1, 0);
        grid.add(wiekLabel, 0, 1);
        grid.add(wiekField, 1, 1);
        if (osoba instanceof Gracz gracz || osoba instanceof MlodyTalent) {
            grid.add(nickLabel, 0, 2);
            grid.add(nickField, 1, 2);
        }
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        TextField finalNickField = nickField;
        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                try {
                    String noweImie = imieField.getText();
                    int nowyWiek = Integer.parseInt(wiekField.getText());
                    String nowyNick = null;
                    if (osoba instanceof Gracz || osoba instanceof MlodyTalent) {
                        nowyNick = finalNickField.getText();
                        controller.modyfikujDaneOsoby(osoba, noweImie, nowyWiek, nowyNick);
                    } else {
                        controller.modyfikujDaneOsoby(osoba, noweImie, nowyWiek);
                    }

                    tabelaOsob.refresh();
                    pokazSzczegoly(osoba);

                } catch (Exception ex) {
                    new Alert(Alert.AlertType.ERROR, "Błąd przy edycji danych: " + ex.getMessage()).showAndWait();
                }
            }
        });
    }

    /**
     * Metoda wywoływana przy zamknięciu aplikacji – zapisuje ekstensję do pliku.
     *
     * @throws Exception jeśli wystąpi błąd przy zapisie danych
     */
    @Override
    public void stop() throws Exception {
        try {
            ObjectPlus.saveExtent();
            System.out.println("Ekstensja została pomyślnie zapisana przy zamykaniu aplikacji.");
        } catch (IOException e) {
            System.err.println("Błąd podczas zapisywania ekstensji: " + e.getMessage());
        }
        super.stop();
    }
}
