import Ekstensje.ObjectPlus;
import Enums.Rola;
import Enums.TypOsoby;
import GUI.MainWindow;
import Model.Adres;
import Model.Mecz;
import Model.Personel.*;
import Model.Turniej.*;
import Enums.Posada;
import Services.OsobaFactory;
import javafx.application.Application;
import java.time.LocalDate;
import java.util.EnumSet;

/**
 * Główna klasa aplikacji uruchamiająca program.
 * Próbuje wczytać zapisane ekstensje obiektów z pliku. W przypadku niepowodzenia
 * tworzy przykładowe dane początkowe i zapisuje je do pliku.
 * Następnie uruchamia interfejs GUI.
 */
public class MainApp {

    public static void main(String[] args) {
        // próba wczytania ekstensji
        try {
            ObjectPlus.loadExtent();
            System.out.println("Ekstensja została pomyślnie wczytana z pliku.");
        } catch (Exception e) {
            // tworzenie danych przykładowych w przypadku nieudanej próby
            System.err.println("Nie udało się wczytać pliku ekstensji. Tworzenie danych początkowych.");
            createInitialData();

        }

        // uruchomienie gui
        Application.launch(MainWindow.class, args);
    }

    /**
     * Metoda tworząca początkowy zestaw danych .
     * Dane są automatycznie dodawane do ekstensji dzięki dziedziczeniu po ObjectPlus.
     */
    private static void createInitialData() {


        // Tworzenie przykładowych osób
        Osoba o1 = OsobaFactory.utworzOsobe(
                TypOsoby.GRACZ,
                "Jan",
                22,
                new Adres("Esportowa", "Warszawa", "00-001", "123123123"),
                "Neo",
                EnumSet.noneOf(Posada.class)
        );

        Osoba o2 = OsobaFactory.utworzOsobe(
                TypOsoby.GRACZ,
                "Jan",
                22,
                new Adres("Esportowa", "Warszawa", "00-001", "123123123"),
                "Xayoo",
                EnumSet.noneOf(Posada.class)
        );

        Osoba o3 = OsobaFactory.utworzOsobe(
                TypOsoby.PRACOWNIK,
                "Anna",
                30,
                new Adres("ulica", "Miasto", "00-000", "123123123"),
                null,
                EnumSet.of(Posada.Trener, Posada.Sekretarz)
        );

        Osoba o4 = OsobaFactory.utworzOsobe(
                TypOsoby.MLODY_TALENT,
                "Kacper",
                15,
                new Adres("Sopot", "lodowa", "80-100", "123123123"),
                "K4cper",
                EnumSet.noneOf(Posada.class)
        );

        Osoba o5 = OsobaFactory.utworzOsobe(
                TypOsoby.PRACUJACY_GRACZ,
                "Adam",
                27,
                new Adres("Gamingowa", "Poznań", "61-100", "123123123"),
                "Killer",
                EnumSet.of(Posada.Trener)
        );

        //tworzenie przykladowego zespołu i turniejów
        Zespół zespół1 = new Zespół("Warszawskie koty");
        SkładZespołu skład1 = new SkładZespołu(zespół1, "Koty główne");

        Turniej turniej1 = new TurniejSR("Koszalin CUP", 10000f);
        CharakterTurnieju kom = new Komercyjny(turniej1);

        Turniej turniej2 = new TurniejARAM("Warszawa Pomaga", 50000f);
        CharakterTurnieju chare = new Charytatywny(turniej2);

        // dodanie graczy do składów i nadanie im roli
        ((Gracz) o5).setRola(Rola.JUNGLE);
        ((Gracz) o2).setRola(Rola.ADC);
        ((Gracz) o1).setRola(Rola.MID);

        ((Gracz) o5).dodajGraczaDoSkladu(skład1);
        ((Gracz) o2).dodajGraczaDoSkladu(skład1);
        ((Gracz) o1).dodajGraczaDoSkladu(skład1);


        // zawarcie kontraktów
        ((Gracz) o5).zawrzyjKontrakt(zespół1, LocalDate.now().plusMonths(6), 3000);
        ((Gracz) o2).zawrzyjKontrakt(zespół1, LocalDate.now().plusMonths(6), 2000);
        ((Gracz) o1).zawrzyjKontrakt(zespół1, LocalDate.now().plusMonths(6), 2300);

        // dodanie meczy
        ((Gracz) o5).addMecze(new Mecz(0,true, 7));
        ((Gracz) o5).addMecze(new Mecz(1,true, 5));
        ((Gracz) o2).addMecze(new Mecz(2,true, 3));
        ((Gracz) o1).addMecze(new Mecz(3,true, 2));

        //dodanie graczy do turniejów
        ((Gracz) o5).dodajTurniej(turniej1);
        ((Gracz) o2).dodajTurniej(turniej1);
        ((Gracz) o1).dodajTurniej(turniej2);

        // próba zapisu do ekstensji
        try {
            ObjectPlus.saveExtent();
            System.out.println("Dane początkowe zostały utworzone i zapisane.");
        } catch (Exception e) {
            System.err.println("Błąd podczas tworzenia lub zapisu ekstensji: " + e.getMessage());
        }
    }
}

