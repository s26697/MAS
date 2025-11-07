package Services;

import Ekstensje.ObjectPlus;
import Enums.Posada;
import Enums.TypOsoby;
import Model.Adres;
import Model.Personel.*;

import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Fabryka do tworzenia instancji obiektów klasy Osoba oraz jej podtypów w zależności od wskazanego enuma TypOsoby.
 */
public class OsobaFactory {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1000);

    public static Osoba utworzOsobe(
            TypOsoby typ,
            String imie,
            int wiek,
            Adres adres,
            String nick,
            EnumSet<Posada> posady
    ) {
        int id = ObjectPlus.getLastUsedId();
        ObjectPlus.setLastUsedId(++id);
        return switch (typ) {
            case GRACZ -> new Gracz(imie, wiek, id, adres, nick);
            case MLODY_TALENT -> new MlodyTalent(imie, wiek, id, adres, nick);
            case PRACOWNIK -> new Pracownik(imie, wiek, id, adres, posady);
            case PRACUJACY_GRACZ -> new PracującyGracz(imie, wiek, id, adres, nick, posady);
        };
    }
}
