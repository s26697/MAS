package Model;

import java.io.Serializable;

/**
 * Klasa reprezentująca pojedynczy mecz w grze.
 * Zawiera informacje o identyfikatorze meczu, wyniku (wygrana/przegrana) oraz statystyce KDA.
 */
public class Mecz implements Serializable {
    private int id;
    private boolean wygrana;
    private float kda;

    public Mecz(int id, boolean wygrana, int kda)  {
        setId(id);
        setWygrana(wygrana);
        setKda(kda);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isWygrana() {
        return wygrana;
    }

    public void setWygrana(boolean wygrana) {
        this.wygrana = wygrana;
    }

    public float getKda() {
        return kda;
    }

    public void setKda(float kda) {
        if (kda < 0)
            throw new IllegalArgumentException("KDA nie może być ujemne!");
        this.kda = kda;
    }

    @Override
    public String toString() {
        return "id meczu : " + getId() + (wygrana ? " zwycięstwo " : " porażka ")
                + "Kda: " + getKda();
    }
}
