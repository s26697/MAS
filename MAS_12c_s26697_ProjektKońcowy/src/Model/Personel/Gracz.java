package Model.Personel;

import Ekstensje.ObjectPlus;
import Enums.Rola;
import Model.Adres;
import Model.Mecz;
import Model.Turniej.Turniej;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Klasa reprezentująca gracza w systemie.
 * Dziedziczy po klasie Osoba i rozszerza ją o informacje specyficzne dla zawodników e-sportowych.
 * Obsługuje powiązania z turniejami, meczami, kontraktami składami zespołów oraz zespołami.
 */
public class Gracz extends Osoba {

    private String nick; //{Unique}
    private final List<Mecz> mecze = new ArrayList<>();
    private List<Turniej> turnieje = new ArrayList<>();
    private List<Kontrakt> kontrakty = new ArrayList<>(); //{bag}
    private SkładZespołu skład;
    private Rola rola;
    private boolean jestCallerem = false; // dla subset
    private WolniStrzelcy wolnyStrzelec; // {XOR}

    /**
     * Konstruktor podstawowy.
     */
    public Gracz(String name, int wiek, int id, Adres adres) {
        super(name, wiek, id, adres);
    }


    /**
     * Konstruktor z atrybutem opcjonalnym nick.
     */
    public Gracz(String name, int wiek, int id, Adres adres, String nick) {
        super(name, wiek, id, adres);
        setNick(nick);
    }

    /**
     * Konstruktor kopiujący przekształcający młody talent w gracza.
     */
    public Gracz(MlodyTalent talent, String nick) {
        super(talent.getImie(), talent.getWiek(), talent.getId(), talent.getAdres());
        this.nick = nick;
    }

    /**
     * Dodaje gracza do określonego składu, z zachowaniem ograniczeń XOR.
     */
    public void dodajGraczaDoSkladu(SkładZespołu skład) {

        if (getWolnyStrzelec() != null) {
            throw new IllegalStateException("Gracz jest już wolnym strzelcem");
        }

        if (getRola() == null) {
            throw new IllegalArgumentException("nie można przypisać gracza bez roli !");
        }

        if (getSkład() == null) {
            setSkład(skład);
            skład.dodajGraczaNaRoli(this);
        }
    }

    /**
     * Usuwa gracza z określonego składu.
     */
    public void usuńGraczaZeSkładu(SkładZespołu skład) {
        if (getSkład() != null) {
            this.skład = null;
            skład.usuńGraczaZRoli(this);
        }
    }

    /**
     * Nawiązujje nowy kontrakt z zespołem.
     */
    public void zawrzyjKontrakt(Zespół zespół, LocalDate czasTrwaniaKontraktu, float wynagrodzenie) {
        new Kontrakt(this, zespół, czasTrwaniaKontraktu, wynagrodzenie);
    }

    /**
     * Dodaje kontrakt do listy.
     * na potrzeby zwrotności
     */
    protected void dodajKontrakt(Kontrakt kontrakt) {
        kontrakty.add(kontrakt);
        sortujKontrakty();
    }

    /**
     * Zrywa kontrakt z zespołem.
     */
    public void usuńKontrakt(Kontrakt kontrakt) {
        if (kontrakt == null || !kontrakty.contains(kontrakt)) {
            System.out.println("Gracz nie ma takiego kontraktu.");

            return;
        }
        kontrakt.usuńKontrakt();
    }


    /**
     * Dodaje gracza do turnieju.
     */
    public void dodajTurniej(Turniej turniej) {
        if (turnieje.contains(turniej)) {
            return;
        }
        turnieje.add(turniej);
        turniej.dodajZawodnika(this);
    }

    /**
     * Usuwa gracza z turnieju.
     */
    public void usuńTurniej(Turniej turniej) {
        if (turnieje.contains(turniej)) {
            turnieje.remove(turniej);
            turniej.usuńZawodnika(this);
        }
    }


    /**
     * Przypisuje gracza do wolnych strzelców.
     */
    public void setWolnyStrzelec(WolniStrzelcy wolniStrzelcy) {
        if (this.skład != null) {
            throw new IllegalStateException("Gracz należy już do składu  nie może zostać wolnym strzelcem.");
        }
        this.wolnyStrzelec = wolniStrzelcy;
    }

    public WolniStrzelcy getWolnyStrzelec() {
        return wolnyStrzelec;
    }

    protected void setCaller(boolean caller) {
        this.jestCallerem = caller;
    }

    public boolean isCaller() {
        return jestCallerem;
    }

    public List<Turniej> getTurnieje() {
        return Collections.unmodifiableList(turnieje);
    }


    public String getNick() {
        return nick;
    }

    //UNIQUE
    public void setNick(String nick) {
        if (ObjectPlus.getExtentFromClass(this.getClass()).stream().anyMatch(gracz -> gracz != this && gracz.getNick().equals(nick))) {
            throw new IllegalArgumentException("ten nick jest juz zajety");
        }
        this.nick = nick;
    }


    public List<Mecz> getMecze() {
        return Collections.unmodifiableList(mecze);
    }

    public void addMecze(Mecz mecz) {
        mecze.add(mecz);
    }

    public void removeMecze(Mecz mecz) {
        mecze.remove(mecz);
    }


    public List<Kontrakt> getKontrakty() {
        return kontrakty;
    }

    private void sortujKontrakty() {
        List<Kontrakt> posortowane = new ArrayList<>(kontrakty);
        posortowane.sort(Kontrakt.KOMPARATOR_PO_DACIE);
        kontrakty = posortowane;
    }

    /**
     * wypisuje kontrakty na konsoli
     */
    public void wypiszKontrakty() {
        System.out.println(getKontrakty().toString());
    }

    /**
     * Oblicza średnie KDA na podstawie rozegranych meczów.
     */
    public double getKda() {

        float suma = 0;
        int licznik = 0;
        for (Mecz mecz : mecze) {
            licznik++;
            suma += mecz.getKda();
        }

        return (float) licznik <= 0 ? 0.0 : (float) suma / licznik;
    }

    public Rola getRola() {
        return rola;
    }

    public void setRola(Rola rola) {
        if (getSkład() != null) {
            skład.zmieńRoleGraczaWSkładzie(this, rola);
        }
        this.rola = rola;
    }

    protected SkładZespołu getSkład() {
        return skład;
    }

    public void setSkład(SkładZespołu skład) {
        if (skład == null) {
            throw new NullPointerException("Skład musi istnieć zanim do niego coś dodasz");
        }
        this.skład = skład;
    }

    @Override
    public double getPrzychod() {
        double przychod = 0;
        for (Kontrakt k : kontrakty) {
            przychod += k.getWynagrodzenie();
        }

        return przychod;
    }

    @Override
    public String toString() {
        return "Gracz " + getImie() + " " + getNick() + " Id" + getId();
    }

    public String wypiszTurnieje() {
        return "Turnieje dla " + (getNick() == null ? getImie() : getNick()) + "\n" + turnieje.toString();
    }

}
