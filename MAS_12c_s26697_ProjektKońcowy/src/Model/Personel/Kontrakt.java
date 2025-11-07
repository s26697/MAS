package Model.Personel;

import Ekstensje.ObjectPlus;

import java.time.LocalDate;
import java.util.Comparator;

/**
 * Klasa reprezentująca kontrakt pomiędzy graczem a zespołem.
 * Zawiera informacje o czasie trwania oraz wynagrodzeniu.
 */
public class Kontrakt extends ObjectPlus {

    private Gracz gracz;
    private Zespół zespół;
    private LocalDate dataZawarciaKontraktu;
    private LocalDate czasZakończeniaKontraktu;
    private float wynagrodzenie;

    /**
     * Komparator kontraktów według daty zakończenia.
     */
    public static final Comparator<Kontrakt> KOMPARATOR_PO_DACIE = Comparator.comparing(Kontrakt::getCzasZakończeniaKontraktu);


    /**
     * Tworzy nowy kontrakt pomiędzy graczem a zespołem, przypisując go do obu stron.
     *
     * @param gracz                    gracz podpisujący kontrakt
     * @param zespół                   zespół podpisujący kontrakt
     * @param czasZakończeniaKontraktu data zakończenia kontraktu (musi być w przyszłości)
     * @param wynagrodzenie            miesięczne wynagrodzenie
     * @throws IllegalArgumentException jeśli podana data jest dzisiejsza lub wcześniejsza,
     *                                  lub wynagrodzenie jest ujemne
     */
    public Kontrakt(Gracz gracz, Zespół zespół, LocalDate czasZakończeniaKontraktu, float wynagrodzenie) {
        setGracz(gracz);
        setZespół(zespół);
        setWynagrodzenie(wynagrodzenie);
        this.dataZawarciaKontraktu = LocalDate.now();
        setCzasZakończeniaKontraktu(czasZakończeniaKontraktu);

        zespół.dodajKontrakt(this);
        gracz.dodajKontrakt(this);
    }

    /**
     * Usuwa kontrakt z list kontraktów gracza i zespołu oraz z ekstensji.
     */
    public void usuńKontrakt() {
        gracz.getKontrakty().remove(this);
        zespół.getKontrakty().remove(this);
        this.removeFromExtent();
    }



    public Gracz getGracz() {
        return gracz;
    }

    protected void setGracz(Gracz gracz) {
        this.gracz = gracz;
    }

    public Zespół getZespół() {
        return zespół;
    }

    protected void setZespół(Zespół zespół) {
        this.zespół = zespół;
    }

    public LocalDate getCzasZakończeniaKontraktu() {
        return czasZakończeniaKontraktu;
    }

    public void setCzasZakończeniaKontraktu(LocalDate czasZakończeniaKontraktu) {
        if (czasZakończeniaKontraktu.isBefore(LocalDate.now()) || czasZakończeniaKontraktu.isEqual(LocalDate.now()))
            throw new IllegalArgumentException("czas trwania kontraktu po dacie załozenia kontraktu");

        this.czasZakończeniaKontraktu = czasZakończeniaKontraktu;
    }

    public float getWynagrodzenie() {
        return wynagrodzenie;
    }

    protected void setWynagrodzenie(float wynagrodzenie) {
        if (wynagrodzenie < 0) throw new IllegalArgumentException("wynagrodzenie nie może byc mniejsze od 0");
        this.wynagrodzenie = wynagrodzenie;
    }

    public LocalDate getDataZawarciaKontraktu() {
        return dataZawarciaKontraktu;
    }

    @Override
    public String toString() {
        return "Kontrakt{" +
                "gracz=" + gracz.getNick() +
                ", zespół=" + zespół.getNazwaZespołu() +
                ", od=" + getDataZawarciaKontraktu() +
                ", do=" + getCzasZakończeniaKontraktu() +
                ", wynagrodzenie=" + getWynagrodzenie() +
                '}';
    }

}
