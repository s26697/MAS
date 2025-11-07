package Model.Personel;

import Ekstensje.ObjectPlus;
import Model.Adres;

/**
 * Klasa abstrakcyjna reprezentująca ogólną osobę w systemie.
 */
public abstract class Osoba extends ObjectPlus {

    private int id;
    private String imie;
    private int wiek;
    private Adres adres;
    private double bilansKonta;

    /**
     * Tworzy nową osobę z podstawowymi danymi.
     */
    public Osoba(String imie, int wiek, int id, Adres adres) {
        try {
            setImie(imie);
            setWiek(wiek);
            setId(id);
            setAdres(adres);
        } catch (Exception e) {
            e.printStackTrace();
            removeFromExtent();
        }
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        if (imie == null || imie.isBlank()) throw new IllegalArgumentException("Imie nie może być puste");
        this.imie = imie;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        if (wiek < 14) throw new IllegalArgumentException("Wiek osoby nie może być mniejszy niż 14 lat");
        this.wiek = wiek;
    }

    public void setId(int id) {
        if (id < 0)
            throw new IllegalArgumentException("pole id osoby nie może być mniejsze niż 0 ");
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(Adres adres) {
        this.adres = adres;
    }

    /**
     * Abstrakcyjna metoda zwracająca przychód osoby.
     * Musi być nadpisana przez klasy dziedziczące.
     */
    public abstract double getPrzychod();

    public double getBilansKonta() {
        return Double.valueOf(bilansKonta);
    }


    public void addBilansKonta(double bilansKonta) {
        this.bilansKonta += bilansKonta;
    }

    @Override
    public String toString() { // przesłonięcie
        return "Osoba " + getImie() + " Wiek " + getWiek() + " id " + getId();
    }


}
