package Model.Personel;

import Ekstensje.ObjectPlus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Klasa reprezentująca zespół w projekcie.
 * Zarządza składami zespołu oraz kontraktami z graczami.
 * Wspiera kompozycję składów oraz asocjację z atrybutem kontraktów.
 */
public class Zespół extends ObjectPlus {

    private String nazwaZespołu;
    private List<Kontrakt> kontrakty = new ArrayList<>(); //{bag}
    private List<SkładZespołu> składyZespołu = new ArrayList<>();
    private static List<SkładZespołu> składyZespołów = new ArrayList<>();

    /**
    * Konstruktor tworzący zespół o podanej nazwie.
     * */
 public Zespół(String nazwaZespołu) {
        setNazwaZespołu(nazwaZespołu);
    }

/**
 * Zawiera kontrakt z graczem na określony czas i wynagrodzenie.
 * Tworzy nowy obiekt kontraktu i dodaje go do listy kontraktów.
 */
 public void zawrzyjKontrakt(Gracz gracz, LocalDate czasZakonczeniaKontraktu, float wynagrodzenie) {
            new Kontrakt(gracz, this, czasZakonczeniaKontraktu, wynagrodzenie);
    }

    protected void dodajKontrakt(Kontrakt kontrakt) {
        kontrakty.add(kontrakt);
        sortujKontrakty();
    }


/**
 * Dodaje skład do zespołu i do globalnej listy składów zespołów.
 */
 protected void dodajSkład(SkładZespołu skład) {
        składyZespołu.add(skład);
        Zespół.addSkładyZespołów(skład);
    }
/**
 * Usuwa skład z zespołu oraz z globalnej listy składów,
 * a także usuwa go z rozszerzenia.
 */
 public void usuńSkład(SkładZespołu skład) {
        if (składyZespołu.contains(skład)) {
            składyZespołu.remove(skład);

            removeSkładyZespołów(skład);
            skład.removeFromExtent();
        }
    }

    // dla użytku do zmiany składu
    protected void usuńSkładZZespołu(SkładZespołu skład) {
        if (składyZespołu.contains(skład)) {
            składyZespołu.remove(skład);

            removeSkładyZespołów(skład);
        }
    }

    @Override
    public void removeFromExtent() {
        for (int i = składyZespołu.size() - 1; i >= 0; i--) {
            składyZespołu.get(i).removeFromExtent();
        }
        super.removeFromExtent();
    }

    //gettery, settery, funkcje pomocnicze

    public List<SkładZespołu> getSkładyZespołu() {
        return składyZespołu;
    }

    protected static List<SkładZespołu> getSkładyZespołów() {
        return składyZespołów;
    }

    public static void  wypiszSkładyZespołów() {

        for (SkładZespołu z : Zespół.składyZespołów) {
            System.out.println(z);
        }
    }

    public static void addSkładyZespołów(SkładZespołu skład) {
        składyZespołów.add(skład);
    }

    public static void removeSkładyZespołów(SkładZespołu skład){
        składyZespołów.remove(skład);
    };

    public String getNazwaZespołu() {
        return nazwaZespołu;
    }

    public void setNazwaZespołu(String nazwaZespołu) {
        if (nazwaZespołu == null || nazwaZespołu.isBlank())
            throw new IllegalArgumentException("nazwa zespołu nie może być pusta");
        this.nazwaZespołu = nazwaZespołu;
    }

    protected List<Kontrakt> getKontrakty() {
        return kontrakty;
    }

    private void sortujKontrakty(){
        List<Kontrakt> posortowane = new ArrayList<>(kontrakty);
        posortowane.sort(Kontrakt.KOMPARATOR_PO_DACIE);
        kontrakty = posortowane;
    }
    public void wypiszKontrakty() {
        System.out.println(getKontrakty());
    }

    @Override
    public String toString() {
        return getNazwaZespołu() + getSkładyZespołu().toString();
    }
}
