package ch.tbz.testdoubles;

import java.util.ArrayList;
import java.util.List;

public class Warenkorb {

    private final List<String> artikel = new ArrayList<>();

    public void hinzufuegen(String name) {
        artikel.add(name);
    }

    public int anzahl() {
        return artikel.size();
    }
}
