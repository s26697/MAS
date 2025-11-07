package Model.Turniej;

/**
 * Klasa reprezentująca turniej w trybie ARAM (All Random All Mid).
 * Dziedziczy po klasie abstrakcyjnej Turniej  wypisuje zasady specyficzne dla trybu ARAM.
 */
 public class TurniejARAM extends Turniej {

    public TurniejARAM(String nazwaTurnieju, float pulaNagród) {
        super(nazwaTurnieju, pulaNagród);
    }

    @Override
    public void printZasady() {
        System.out.println("Tryb ARAM: 5v5, losowe postacie, jedna linia.");
    }
}