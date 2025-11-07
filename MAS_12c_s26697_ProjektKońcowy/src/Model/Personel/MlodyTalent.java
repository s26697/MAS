package Model.Personel;

import Model.Adres;

/**
 * Reprezentuje młody talent, który może w przyszłości zostać profesjonalnym graczem.
 */
public class MlodyTalent extends Osoba {

    private String potencjalnyNick;

    /**
     * Tworzy nową instancję młodego talentu.
     */
    public MlodyTalent(String imie, int wiek, int id, Adres adres, String potencjalnyNick) {
        super(imie, wiek, id, adres);
        this.potencjalnyNick = potencjalnyNick;
    }

    /**
     * Przekształca młodego talentu w pełnoprawnego gracza.
     * Usuwa aktualną instancję z ekstensji i tworzy nową instancję klasy gracz
     * @param aktualnyNick nowy nick, który będzie używany jako gracz
     * @return instancja klasy Gracz
     * @throws IllegalStateException jeśli wiek gracza jest mniejszy niż 15
     */
    public Gracz awansujDoGracza(String aktualnyNick) {
        if (getWiek() < 15) {
            throw new IllegalStateException("Za młody na awans do gracza");
        }
        this.removeFromExtent();

        Gracz nowyGracz = new Gracz(this, potencjalnyNick);

        return nowyGracz;
    }

    @Override
    public double getPrzychod() {
        return 0; // Młody talent nie ma jeszcze przychodu
    }

    @Override
    public String toString() {
        return "MlodyTalent " + getImie() + ", potencjalny nick=" + potencjalnyNick + "";
    }

    public String getNick() {
        return  potencjalnyNick;
    }

    public void setNick(String nick) {
        this.potencjalnyNick = nick;
    }
}
