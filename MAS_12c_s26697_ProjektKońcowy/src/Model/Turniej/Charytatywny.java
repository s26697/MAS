package Model.Turniej;

/**
 * Klasa reprezentująca charakter turnieju charytatywnego.
 * W przypadku tego charakteru wygrane nie mogą być wypłacone,
 * a pula nagród jest przeznaczana na cele charytatywne.
 */
public class Charytatywny extends CharakterTurnieju {

    public Charytatywny(Turniej turniej) {
        super(turniej);
    }

    @Override
    public String toString() {
        return "Charytatywny";
    }

    @Override
    public void wyplacWygrana() {
        throw new UnsupportedOperationException("pieniadze z turnieju charetatywnego nie moga byc wyplacone");
    }
}
