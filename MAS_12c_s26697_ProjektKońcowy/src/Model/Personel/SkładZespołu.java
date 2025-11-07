package Model.Personel;

import Ekstensje.ObjectPlus;
import Enums.Rola;

import java.util.*;

/**
 * Klasa reprezentująca skład zespołu, będący kompozycją zespołu
 * Umożliwia zarządzanie przypisanymi graczami na poszczególnych rolach,
 * obsługuje callerów oraz kontroluje maksymalną liczbę graczy w składzie.
 */
public class SkładZespołu extends ObjectPlus {

    private String nazwaSkładu;
    private Zespół zespół;
    private static final int MAX_GRACZY = 5;
    private Map<Rola, Gracz> przypisaniGracze = new TreeMap<>();
    private List<Gracz> callerzy = new ArrayList<>(); //{subset}

    /**
     * Konstruktor tworzący skład zespołu z przypisaniem do określonego zespołu i nazwą składu.
     */
    public SkładZespołu(Zespół zespół, String nazwaSkładu) {
        if (Zespół.getSkładyZespołów().stream().anyMatch(s -> s == this)) {
            throw new IllegalStateException("Ten skład jest już przypisany do jakiegoś zespołu!");
        }
        this.zespół = zespół;
        this.nazwaSkładu = nazwaSkładu;
        zespół.dodajSkład(this); // kompozycja dodanie do listy

    }

    /**
     * Ustawia gracza jako caller w składzie.
     * Gracz musi być już przypisany do składu.
     */
    public void ustawCallera(Gracz gracz) {
        if (!przypisaniGracze.containsValue(gracz)) {
            throw new IllegalArgumentException("Gracz nie jest przypisany do składu – nie może być callerem.");
        }
        callerzy.add(gracz);
        gracz.setCaller(true);
    }


    /**
     * Zmienia przypisanie składu do nowego zespołu.
     * Usuwa skład ze starego zespołu i dodaje do nowego.
     */
    public void zmieńZespół(Zespół nowyZespół) {
        if (nowyZespół == null) {
            throw new IllegalArgumentException("Nowy zespół nie może być nullem.");
        }
        if (getZespół() == nowyZespół) {
            System.out.println("Skład już należy do tego zespołu.");
            return;
        }
        if (getZespół() != null) {
            getZespół().usuńSkładZZespołu(this);
        }

        this.zespół = nowyZespół;
        nowyZespół.dodajSkład(this);
    }


    @Override
    public void removeFromExtent() {
        if (zespół != null) {
            zespół.usuńSkład(this);
            zespół = null;
        }
        Zespół.getSkładyZespołów().remove(this);
        super.removeFromExtent();
    }

    /**
     * Dodaje gracza do składu na określoną rolę.
     * Sprawdza ograniczenia dotyczące liczby graczy, przypisania roli oraz statusu wolnego strzelca.
     */

    public void dodajGraczaNaRoli(Gracz gracz) {
        if (gracz.getWolnyStrzelec() != null) {
            throw new IllegalStateException("Gracz jest już wolnym strzelcem");
        }

        if (przypisaniGracze.size() >= MAX_GRACZY) {
            throw new IllegalStateException("Nie można dodać więcej graczy – skład jest pełny.");
        }

        if (gracz.getRola() == null) {
            throw new IllegalArgumentException("Nie można przypisac gracza bez roli");
        }
        if (przypisaniGracze.containsKey(gracz.getRola())) {
            return;
        }
        przypisaniGracze.put(gracz.getRola(), gracz);
        gracz.dodajGraczaDoSkladu(this);
    }

    /**
     * Usuwa gracza ze składu wraz z przypisaną rolą.
     * Jeśli gracz jest callerem, usuwa go także z listy callerów.
     */
    public void usuńGraczaZRoli(Gracz gracz) {
        if (!przypisaniGracze.containsKey(gracz.getRola())) {
            return;
        }
        przypisaniGracze.remove(gracz.getRola());
        gracz.usuńGraczaZeSkładu(this);

        if (callerzy.contains(gracz)) {
            callerzy.remove(gracz);
            gracz.setCaller(false);
        }
    }

    /**
     * Zmienia rolę gracza w składzie.
     * Jeśli nowa rola jest już zajęta, gracz zostaje usunięty ze składu.
     */
    protected void zmieńRoleGraczaWSkładzie(Gracz gracz, Rola nowaRola) {
        if (przypisaniGracze.containsKey(nowaRola)) {

            przypisaniGracze.remove(gracz.getRola());
            gracz.setSkład(null);

            System.out.println("nowa rola gracza jest już zajęta. gracz został usunięty ze składu");
            return;
        }
        przypisaniGracze.remove(gracz.getRola());
        przypisaniGracze.put(nowaRola, gracz);
    }

    /**
     * Pobiera gracza przypisanego do określonej roli.
     */
    public Gracz pobierzGraczaZRoli(Rola rola) {
        return przypisaniGracze.get(rola);
    }

    public List<Gracz> getCallerzy() {
        return Collections.unmodifiableList(callerzy);
    }

    public void wypiszSkład() {
        System.out.println("Skład zespołu: ");
        przypisaniGracze.forEach((rola, gracz) ->
                System.out.println("Rola: " + rola + " " + gracz));
    }

    public Map<Rola, Gracz> getPrzypisaniGracze() {
        return przypisaniGracze;
    }

    public Zespół getZespół() {
        return zespół;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nazwaSkładu);
        getPrzypisaniGracze().forEach((rola, gracz) ->
                sb.append(" Rola: ").append(rola).append(" ").append(gracz).append("\n")
        );
        String s = sb.toString();
        return s;
    }
}
