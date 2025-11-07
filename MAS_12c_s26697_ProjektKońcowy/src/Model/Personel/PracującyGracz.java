package Model.Personel;

import Enums.Posada;
import Interfaces.IPracownik;
import Model.Adres;

import java.util.EnumSet;

/**
 * Klasa reprezentująca pracującego gracza, który dziedziczyy klase Gracz
 * oraz implementuje interfejs IPracownik.
 * Obiekt tej klasy łączy w sobie cechy gracza oraz pracownika z przypisanymi stanowiskami i pensją.
 */
public class PracującyGracz extends Gracz implements IPracownik {

    EnumSet<Posada> posadyPracownika;
    private double pensja;

    /**
     * Konstruktor tworzący pracującego gracza z podstawowymi danymi oraz zestawem stanowisk.
     */
    public PracującyGracz(String name, int wiek, int id, Adres adres, EnumSet<Posada> posadyPracownika) {
        super(name, wiek, id, adres);
        this.posadyPracownika = posadyPracownika;
        if (posadyPracownika == null || posadyPracownika.isEmpty()) {
            super.removeFromExtent();
            throw new IllegalArgumentException("Pracownik musi mieć przynajmniej jedną rolę.");

        }
    }

    /**
     * Konstruktor tworzący pracującego gracza z atrybutem obcjonalnym nick.
     */
    public PracującyGracz(String name, int wiek, int id, Adres adres, String nick, EnumSet<Posada> posadyPracownika) {
        super(name, wiek, id, adres, nick);
        this.posadyPracownika = posadyPracownika;
        if (posadyPracownika == null || posadyPracownika.isEmpty()) {
            super.removeFromExtent();
            throw new IllegalArgumentException("Pracownik musi mieć przynajmniej jedną rolę.");

        }
    }

    @Override
    public EnumSet<Posada> getPosadyPracownika() {
        return posadyPracownika;
    }


    public double getPensja() {
        pensja = getPrzychod();
        return pensja;
    }

    @Override
    public double getPrzychod() {
        double przychodGracza = 0;
        przychodGracza += super.getPrzychod();

        if (posadyPracownika == null) {
            throw new UnsupportedOperationException("Lista posad jest pusta");
        }
        double przychodPracownika = 0;
        for (Posada p : posadyPracownika) {
            przychodPracownika += p.getPensja();
        }
        return przychodGracza + przychodPracownika;
    }
}
