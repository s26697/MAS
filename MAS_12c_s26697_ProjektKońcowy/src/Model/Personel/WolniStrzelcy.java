package Model.Personel;

import Ekstensje.ObjectPlus;

import java.util.ArrayList;
import java.util.List;

/**
 * Klasa reprezentująca zbiór wolnych strzelców, czyli graczy nieprzypisanych do żadnego składu.
 */
public class WolniStrzelcy extends ObjectPlus {

    private List<Gracz> gracze = new ArrayList<>();


    public void dodajGracza(Gracz gracz) {
        if (gracz.getSkład() != null) {
            throw new IllegalStateException("Gracz jest już przypisany do składu i nie może być wolnym strzelcem.");
        }
        if (gracze.contains(gracz)) {
            throw new IllegalArgumentException("Gracz już jest wolnym strzelcem.");
        }
        gracze.add(gracz);
        gracz.setWolnyStrzelec(this);
    }


    public void usunGracza(Gracz gracz) {
        if (!gracze.contains(gracz)) {
            throw new IllegalArgumentException("Gracz nie jest wolnym strzelcem.");
        }
        gracze.remove(gracz);
        gracz.setWolnyStrzelec(null);
    }


    public List<Gracz> getGracze() {
        return gracze;
    }
}
