package GUI;

import Ekstensje.ObjectPlus;
import Enums.Posada;
import Interfaces.IPracownik;
import Model.Mecz;
import Model.Personel.*;
import Model.Turniej.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.time.LocalDate;
import java.util.Random;

/**
 * Klasa kontrolera pośrednicząca między warstwą GUI a logiką biznesową.
 * Odpowiada za zarządzanie danymi wyświetlanymi i modyfikowanymi w GUI.
 */
public class MainController {

    /** Lista wszystkich osób (gracze, talenty, pracownicy) */
    private ObservableList<Osoba> osoby = FXCollections.observableArrayList();

    /** Lista zespołów */
    private ObservableList<Zespół> zespoly = FXCollections.observableArrayList();

    /** Lista turniejów */
    private ObservableList<Turniej> turnieje = FXCollections.observableArrayList();

    /**
     * Konstruktor inicjalizujący kontroler – pobiera dane z ekstensji.
     */
    public MainController() {
        osoby.addAll(ObjectPlus.getAllOfType(Osoba.class));
        zespoly.addAll(ObjectPlus.getExtentFromClass(Zespół.class));
        turnieje.addAll(ObjectPlus.getAllOfType(Turniej.class));
    }

    /**
     * Zwraca listę dostępnych turniejów.
     *
     * @return lista turniejów
     */
    public ObservableList<Turniej> getTurnieje() {
        return turnieje;
    }

    /**
     * Zwraca listę dostępnych osób.
     *
     * @return lista osób
     */
    public ObservableList<Osoba> getOsoby() {
        return osoby;
    }

    /**
     * Zwraca listę dostępnych zespołów.
     *
     * @return lista zespołów
     */
    public ObservableList<Zespół> getZespoly() {
        return zespoly;
    }

    /**
     * Dodaje nową osobę do listy.
     *
     * @param osoba obiekt osoby do dodania
     */
    public void dodajOsobe(Osoba osoba) {
        osoby.add(osoba);
        zapiszEkstensje();
    }

    /**
     * Usuwa osobę z listy.
     *
     * @param osoba obiekt osoby do usunięcia
     */
    public void usunOsobe(Osoba osoba) {
        osoby.remove(osoba);
        zapiszEkstensje();
    }


    /**
     * Modyfikuje dane osoby – imię, wiek oraz nick (dla graczy i talentów).
     *
     * @param osoba obiekt osoby do modyfikacji
     * @param imie nowe imię
     * @param wiek nowy wiek
     * @param nick nowy nick (jeśli dotyczy)
     */
    public void modyfikujDaneOsoby(Osoba osoba, String imie, int wiek, String nick) {
        osoba.setImie(imie);
        osoba.setWiek(wiek);
        if (osoba instanceof Gracz) {
            ((Gracz) osoba).setNick(nick);
        } else {
            ((MlodyTalent) osoba).setNick(nick);
        }
        zapiszEkstensje();
    }

    /**
     * Modyfikuje dane osoby – tylko imię i wiek.
     *
     * @param osoba obiekt osoby do modyfikacji
     * @param imie nowe imię
     * @param wiek nowy wiek
     */
    public void modyfikujDaneOsoby(Osoba osoba, String imie, int wiek) {
        osoba.setImie(imie);
        osoba.setWiek(wiek);
        zapiszEkstensje();
    }

    /**
     * Dodaje turniej do gracza.
     *
     * @param gracz obiekt gracza
     * @param turniej turniej do dodania
     */
    public void dodajTurniejDoGracza(Gracz gracz, Turniej turniej) {
        gracz.dodajTurniej(turniej);
        zapiszEkstensje();
    }

    /**
     * Usuwa turniej od gracza.
     *
     * @param gracz obiekt gracza
     * @param turniej turniej do usunięcia
     */
    public void usunTurniej(Gracz gracz, Turniej turniej) {
        gracz.usuńTurniej(turniej);
        zapiszEkstensje();
    }

    /**
     * Dodaje mecz do gracza.
     *
     * @param gracz obiekt gracza
     * @param czyWygral czy mecz był wygrany
     * @param kda współczynnik KDA
     */
    public void dodajMeczDoGracza(Gracz gracz, boolean czyWygral, int kda) {
        Mecz mecz = new Mecz(new Random().nextInt(), czyWygral, kda);
        gracz.addMecze(mecz);
        zapiszEkstensje();
    }

    /**
     * Usuwa mecz z gracza.
     *
     * @param gracz obiekt gracza
     * @param mecz mecz do usunięcia
     */
    public void usunMecz(Gracz gracz, Mecz mecz) {
        gracz.removeMecze(mecz);
        zapiszEkstensje();
    }

    /**
     * Zawiera kontrakt pomiędzy graczem a zespołem.
     *
     * @param gracz gracz
     * @param zespół zespół
     * @param koniec data zakończenia kontraktu
     * @param wynagrodzenie kwota kontraktu
     */
    public void dodajKontrakt(Gracz gracz, Zespół zespół, LocalDate koniec, float wynagrodzenie) {
        zespół.zawrzyjKontrakt(gracz, koniec, wynagrodzenie);
        zapiszEkstensje();
    }

    /**
     * Usuwa kontrakt przypisany do gracza.
     *
     * @param gracz gracz
     * @param kontrakt kontrakt do usunięcia
     */
    public void usunKontrakt(Gracz gracz, Kontrakt kontrakt) {
        gracz.usuńKontrakt(kontrakt);
        zapiszEkstensje();
    }

    /**
     * Dodaje obowiązek (posadę) pracownikowi.
     *
     * @param pracownik obiekt implementujący interfejs IPracownik
     * @param posada posada do dodania
     */
    public void dodajObowiazek(IPracownik pracownik, Posada posada) {
        pracownik.getPosadyPracownika().add(posada);
        zapiszEkstensje();
    }

    /**
     * Usuwa obowiązek (posadę) pracownikowi.
     *
     * @param pracownik obiekt implementujący interfejs IPracownik
     * @param posada posada do usunięcia
     */
    public void usunObowiazek(IPracownik pracownik, Posada posada) {
        pracownik.getPosadyPracownika().remove(posada);
        zapiszEkstensje();
    }
    /**
     * Zapisuje aktualny stan ekstensji do pliku.
     * Metoda jest wywoływana po każdej operacji modyfikującej dane.
     */
    private void zapiszEkstensje() {
        try {
            ObjectPlus.saveExtent();
            System.out.println("Ekstensja została pomyślnie automatycznie zapisana.");
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Błąd podczas automatycznego zapisywania stanu: " + e.getMessage()).showAndWait();
            System.err.println("Błąd podczas zapisywania ekstensji: " + e.getMessage());
        }
    }
}
