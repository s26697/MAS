package Model.Turniej;

import Ekstensje.ObjectPlus;
import Model.Personel.Gracz;

/**
 * Abstrakcyjna klasa reprezentująca charakter turnieju.
 * Definiuje podstawowe działania związane z turniejem, takie jak wpłata na fundację
 * oraz wypłata wygranej dla zawodników.
 */
public abstract class CharakterTurnieju extends ObjectPlus {
    /**
     * Metoda realizująca wpłatę całej puli nagród na cele charytatywne.
     * Wypisuje komunikat o dokonaniu wpłaty.
     */
    public void wplacNaFundacje() {
        System.out.println("Wpłacono: " + getTurniej().getPulaNagród() + "zł na cele charetatywne");
    }

    /**
     * Metoda realizująca wypłatę wygranej.
     * Cała pula nagród jest dzielona równomiernie między wszystkich zawodników w turnieju.
     */
    public void wyplacWygrana() {
        double pula = getTurniej().getPulaNagród();

        for (Gracz g : getTurniej().getZawodnicy()) {
            g.addBilansKonta(pula / getTurniej().getZawodnicy().size());
        }
    }

    private Turniej turniej;

    /**
     * Konstruktor tworzący charakter turnieju dla podanego turnieju.
     */
    public CharakterTurnieju(Turniej turniej) {

        if (turniej == null) throw new IllegalArgumentException("Turniej nie może być null");
        this.turniej = turniej;
        turniej.setCharakterTurnieju(this);
    }

    /**
     * Usuwanie charakteru turnieju jest niedozwolone z poziomu tej klasy.
     * Usuwanie powinno być wykonywane tylko przez klasę Turniej.
     */
    @Override
    public void removeFromExtent() {
        throw new UnsupportedOperationException("Usuwanie możliwe tylko przez Turniej.");
    }

    /**
     * Metoda pomocnicza pozwalająca usunąć charakter turnieju z rozszerzenia,
     * wywoływana przez klasę Turniej.
     */
    protected void removeCharakterFromExtentByTurniej() {
        super.removeFromExtent();
    }

    public Turniej getTurniej() {
        return turniej;
    }

    public abstract String toString();

}
