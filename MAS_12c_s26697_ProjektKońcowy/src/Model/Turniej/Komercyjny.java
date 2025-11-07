package Model.Turniej;

/**
 * Klasa reprezentująca charakter turnieju komercyjnego.
 * W tym typie turnieju nie ma możliwości wpłaty pieniędzy na fundację.
 */
public class Komercyjny extends CharakterTurnieju{
    public Komercyjny(Turniej turniej) {
        super(turniej);
    }

    @Override
    public String toString() {
        return "Komercyjny";
    }

    @Override
    public void wplacNaFundacje() {
        throw new UnsupportedOperationException("pieniadze z turnieju komercyjnego nie moga byc zdonejtowane");
    }

}
