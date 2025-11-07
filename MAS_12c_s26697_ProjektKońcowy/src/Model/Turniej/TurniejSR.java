package Model.Turniej;

/**
 * Klasa reprezentująca turniej w trybie Summoner's Rift (SR).
 * Dziedziczy po klasie abstrakcyjnej Turniej i wypisuje zasady specyficzne dla trybu SR.
 */
 public class TurniejSR extends Turniej {

    public TurniejSR(String nazwaTurnieju, float pulaNagród) {
        super(nazwaTurnieju, pulaNagród);
    }

    @Override
    public void printZasady() {
        System.out.println("Tryb Summoner's Rift: 5v5, klasyczna mapa, wybór bohaterów.");
    }
}
