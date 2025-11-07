package Enums;

public enum Posada {

    PomocTechniczna(2000),
    OsobaSprzątająca(1400),
    Monter(1000),
    Trener(3000),
    Sekretarz(2400);

    private double pensja;
    private Posada(double pensja) {
        this.pensja = pensja;
    }

    public double getPensja() {
        return pensja;
    }

    public String toString(){
        return this.name() + " (" + this.pensja + ") ";
    }
}
