package Ekstensje;

import java.io.*;
import java.util.*;

/**
 * Klasa bazowa implementująca wzorzec ObjectPlus umożliwiający
 * śledzenie ekstensji obiektów w aplikacji. Dodatkowo wspiera
 * trwałość ekstensji poprzez zapis i odczyt do/z pliku.
 */
public class ObjectPlus implements Serializable {
    private static Map<Class<?>, List<Object>> extent = new HashMap<>();

    public static final String EXTENT_NAZWA = "ObjectPlus.data";

    private static int lastUsedId = 0;

    /**
     * Konstruktor domyślny. Automatycznie dodaje obiekt do ekstensji jego klasy.
     */
    public ObjectPlus() {
        addToExtent();
    }

    /**
     * Zwraca niemodyfikowalną listę obiektów określonej klasy.
     *
     * @param <T> typ obiektu
     * @param c klasa, której ekstensję chcemy pobrać
     * @return lista obiektów danego typu
     */
    public static <T> List<T> getExtentFromClass(Class<T> c) {
        extent.computeIfAbsent(c, k -> new ArrayList<>());
        List<T> result = (List<T>) Collections.unmodifiableList(extent.get(c));
        return result;
    }

    /**
     * Dodaje bieżący obiekt do ekstensji jego klasy.
     */
    private void addToExtent() {
        extent.computeIfAbsent(this.getClass(), k -> new ArrayList<>()).add(this);
    }

    /**
     * Usuwa bieżący obiekt z ekstensji jego klasy.
     */
    public void removeFromExtent() {
        List<Object> list = extent.get(this.getClass());
        if (list != null) {
            list.remove(this);
        }
    }

    /**
     * Zapisuje ekstensję oraz ostatnio używane ID do pliku.
     *
     * @throws IOException w przypadku błędu zapisu
     */
    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_NAZWA))) {
            oos.writeInt(lastUsedId);
            oos.writeObject(extent);
        }
    }

    /**
     * Wczytuje ekstensję oraz ostatnio używane ID z pliku.
     *
     * @throws IOException w przypadku błędu odczytu
     * @throws ClassNotFoundException jeśli wystąpi problem z deserializacją
     */
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_NAZWA))) {
            lastUsedId = ois.readInt();
            extent = (Map<Class<?>, List<Object>>) ois.readObject();
        }
    }

    /**
     * Zwraca wszystkie obiekty klas dziedziczących po podanym typie (rekurencyjnie).
     *
     * @param <T> typ bazowy
     * @param superType nadklasa, której podtypy mają być uwzględnione
     * @return lista obiektów wszystkich klas dziedziczących po superType
     */
    public static <T> List<T> getAllOfType(Class<T> superType) {
        List<T> result = new ArrayList<>();
        for (Map.Entry<Class<?>, List<Object>> entry : extent.entrySet()) {
            if (superType.isAssignableFrom(entry.getKey())) {
                for (Object obj : entry.getValue()) {
                    result.add(superType.cast(obj));
                }
            }
        }
        return result;
    }

    public static int getLastUsedId() {
        return lastUsedId;
    }

    public static void setLastUsedId(int id) {
        lastUsedId = id;
    }
}
