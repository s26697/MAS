package Model;

import java.io.Serializable;

/**
 * Klasa reprezentująca adres zamieszkania lub siedziby,
 * zawiera informacje o ulicy, mieście, kodzie pocztowym oraz numerze telefonu.
 */
public class Adres implements Serializable {

    private String ulica;
    private String miasto;
    private String zip;
    private String numerTelefonu;
    private static final String PrawidłowyNumerTelefonuRegex = "^[1-9][0-9]{8}$"; // ograniecznie atrybutu statyczne

    public Adres(String ulica, String miasto, String zip, String numerTelefonu) {
        setUlica(ulica);
        setMiasto(miasto);
        setZip(zip);
        setNumerTelefonu(numerTelefonu);
    }

    public String getUlica() {
        return ulica;
    }

    public void setUlica(String ulica) {
        if (ulica == null || ulica.isBlank()) {
            throw new IllegalArgumentException("pole ulica nie może być puste");
        }
        this.ulica = ulica;
    }

    public String getMiasto() {

        return miasto;
    }

    public void setMiasto(String miasto) {
        if (miasto == null || miasto.isBlank()) {
            throw new IllegalArgumentException("pole miasto nie może być puste");
        }
        this.miasto = miasto;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        if (zip == null || zip.isBlank()) {
            throw new IllegalArgumentException("pole zip nie może być puste");
        }
        this.zip = zip;
    }

    public String getNumerTelefonu() {
        return numerTelefonu;
    }

    public void setNumerTelefonu(String numerTelefonu) {
        if (!numerTelefonu.matches(PrawidłowyNumerTelefonuRegex))
            throw new IllegalArgumentException("numer telefonu musi byc prawidłowy");
        this.numerTelefonu = numerTelefonu;
    }
}
