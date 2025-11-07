package Model.Personel;

import Enums.Posada;
import Interfaces.IPracownik;
import Model.Adres;

import java.util.EnumSet;

/**
 * Klasa reprezentująca pracownika w systemie.
 * Dziedziczy po klasie Osoba i implementuje interfejs IPracownink,
 * co oznacza, że może pełnić jedną lub więcej ról zdefiniowanych w enumie Posada.
 * Rola pracownika ma wpływ na obliczany przychód oraz dostępne zachowania.
 */
public class Pracownik extends Osoba implements IPracownik {

    private double pensja;
    EnumSet<Posada> posadyPracownika;

    /**
     * Konstruktor tworzący nowego pracownika.
     */
    public Pracownik(String imie, int wiek, int id, Adres adres, EnumSet<Posada> posadyPracownika) {
        super(imie, wiek, id, adres);
        this.posadyPracownika = posadyPracownika;

        if (posadyPracownika == null || posadyPracownika.isEmpty()) {
            super.removeFromExtent();
            throw new IllegalArgumentException("Pracownik musi mieć przynajmniej jedną rolę.");

        }

    }

    /**
     * Oblicza przychód pracownika na podstawie przypisanych ról.
     * Każda rola ma przypisaną pensję.
     *
     * @return łączny przychód wynikający z ról
     */
    @Override
    public double getPrzychod() {
        if (posadyPracownika == null) {
            throw new UnsupportedOperationException("Lista posad jest pusta");
        }
        double przychod = 0;
        for (Posada p : posadyPracownika) {
            przychod += p.getPensja();
        }

        return przychod;
    }

    @Override
    public double getPensja() {
        pensja = getPrzychod();
        return pensja;
    }

    public EnumSet<Posada> getPosadyPracownika() {
        return posadyPracownika;
    }

    @Override
    public String toString() {
        return "Pracownik{" + getImie() + ", role=" + posadyPracownika + "}";
    }

}
