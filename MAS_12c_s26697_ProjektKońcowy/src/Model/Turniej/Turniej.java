package Model.Turniej;

import Ekstensje.ObjectPlus;
import Model.Personel.Gracz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstrakcyjna klasa reprezentująca turniej.
 * Zawiera podstawowe informacje o turnieju, takie jak nazwa, pula nagród
 * oraz lista zawodników. Obsługuje także charakter turnieju (wieloaspektowe dziedziczenie).
 */
public abstract class Turniej extends ObjectPlus {

    private String nazwaTurnieju;
    private Float pulaNagród;
    private List<Gracz> zawodnicy = new ArrayList<>();
    private CharakterTurnieju charakterTurnieju;

    /**
     * Konstruktor tworzący turniej o podanej nazwie i puli nagród.
     */
    public Turniej(String nazwaTurnieju, float pulaNagród) {
        try {
            setNazwaTurnieju(nazwaTurnieju);
            setPulaNagród(pulaNagród);

        } catch (Exception e) {
            e.printStackTrace();
            removeFromExtent();
        }

    }

    /**
     * Ustawia charakter turnieju. Charakter można ustawić tylko raz.
     */
    protected void setCharakterTurnieju(CharakterTurnieju charakterTurnieju) {
        if (this.charakterTurnieju != null) throw new IllegalStateException("Charakter turnieju nie może ulec zmianie");
        if (charakterTurnieju == null) throw new IllegalArgumentException("Charakter nie może być null");

        this.charakterTurnieju = charakterTurnieju;

    }

    public CharakterTurnieju getCharakterTurnieju() {
        return charakterTurnieju;
    }

    @Override
    public void removeFromExtent() {

        charakterTurnieju.removeCharakterFromExtentByTurniej();
        super.removeFromExtent();
    }


    /**
     * Dodaje zawodnika do turnieju.
     * Jeśli zawodnik jest już na liście, nic nie robi.
     */
    public void dodajZawodnika(Gracz zawodnik) {
        if (zawodnicy.contains(zawodnik)) {
            return;
        }
        zawodnicy.add(zawodnik);
        zawodnik.dodajTurniej(this);
    }

    /**
     * Usuwa zawodnika z turnieju.
     * Jeśli zawodnik nie jest na liście, nic nie robi.
     */
    public void usuńZawodnika(Gracz zawodnik) {
        if (zawodnicy.contains(zawodnik)) {
            zawodnicy.remove(zawodnik);
            zawodnik.usuńTurniej(this);
        }
    }
    //getery i setery

    public List<Gracz> getZawodnicy() {
        return Collections.unmodifiableList(zawodnicy);
    }


    public String getNazwaTurnieju() {
        return nazwaTurnieju;
    }

    public void setNazwaTurnieju(String nazwaTurnieju) {
        if (nazwaTurnieju == null || nazwaTurnieju.isBlank())
            throw new IllegalArgumentException("Pole nazwaTurnieju nie może być puste");
        this.nazwaTurnieju = nazwaTurnieju;
    }

    public Float getPulaNagród() {
        return pulaNagród;
    }

    //ogranieczenie atrybutu dynamiczne
    public void setPulaNagród(Float pulaNagród) {
        if (pulaNagród < 0) throw new IllegalArgumentException("Pole pulaNagród nie może być mniejsze od 0");

        if (this.pulaNagród != null && pulaNagród < getPulaNagród())
            throw new IllegalArgumentException("Pula nagród nie może się zmniejszyć"); //dynamic

        this.pulaNagród = pulaNagród;
    }

    public abstract void printZasady();

    @Override
    public String toString() {
        return "Nazwa turnieju: " + getNazwaTurnieju() + "\nPulaNagród: " + getPulaNagród() + "\nTyp: " + getCharakterTurnieju() + "\nListaZawodników: " + zawodnicy.toString() + "\n";
    }
}
