package Interfaces;

import Enums.Posada;

import java.util.EnumSet;

/**
 * Interfejs `IPracownik` reprezentuje pracownika posiadającego jedną lub więcej ról w systemie.
 * Łączy zachowania wynikające z różnych specjalizacji (Trener, Sekretarz, Monter itd.).
 * Implementacje powinny przechowywać zbiór posiadanych Posad i egzekwować je przed wykonaniem operacji.
 */
public interface IPracownik extends IMonter, ISekretarz, IOsobaSprzatajaca, IPomocTechniczna, ITrener{

    EnumSet<Posada> getPosadyPracownika();

    @Override
    public default void przygotujStanowisko() {
        sprawdzRole(Posada.Monter);
        System.out.println("Montowanie sprzętu...");
    }

    @Override
    public default void posprzataj() {
        sprawdzRole(Posada.OsobaSprzątająca);
        System.out.println("Sprzątanie...");
    }

    @Override
    public default void naprawSprzet() {
        sprawdzRole(Posada.PomocTechniczna);
        System.out.println("Naprawianie Sprzetu...");
    }

    @Override
    public default void prowadzNotatki() {
        sprawdzRole(Posada.Sekretarz);
        System.out.println("Prowadzenie notatek...");
    }
    @Override
    public default void prowadzTrening() {
        sprawdzRole(Posada.Trener);
        System.out.println("Prowadzenie Treningu...");
    }

     double getPensja();

    /**
     * Sprawdza, czy pracownik posiada daną rolę. Jeśli nie, rzuca wyjątek.
     *
     * @param posada rola do sprawdzenia
     * @throws UnsupportedOperationException jeśli pracownik nie ma danej roli
     */
    private void sprawdzRole(Posada posada) {
        if (!getPosadyPracownika().contains(posada)) {
            throw new UnsupportedOperationException("Brak roli: " + posada.name());
        }
    }

    double getPrzychod();
}
