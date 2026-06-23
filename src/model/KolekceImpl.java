package model;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class KolekceImpl implements Kolekce {
    private List<Karta> karty =  new ArrayList<Karta>();

    @Override
    public void pridatKartu(Karta karta) {
        karty.add(karta);
    }

    @Override
    public void odebratKartu(Karta karta) {
        karty.remove(karta);
    }

    @Override
    public List<Karta> getKarty() {
        return karty;
    }

    @Override
    public Karta najdiKartu(String nazev) {
        for (Karta karta : karty) {
            if (karta.getNazev().equalsIgnoreCase(nazev)) {
                return karta;
            }
        }
        return null;
    }

    @Override
    public double getCelkovaCena() {
       double cena = 0;
       for (Karta karta : karty) {
           cena += karta.getCena() * karta.getMnozstvi();
       }
       return cena;
    }

    @Override
    public int getPocetKaret() {
        int pocetKaret = 0;
        for (Karta karta : karty) {
            pocetKaret += karta.getMnozstvi();
        }
        return pocetKaret;
    }

    @Override
    public List<Karta> filtrujPodleRarity(EnumSet<Rarita> rarity) {
        List<Karta> rKarty = new ArrayList<>();

        if (rarity == null || rarity.isEmpty()) {
            return new ArrayList<>(karty);
        }

        for (Karta k : karty) {

            if (rarity.contains(k.getRarita())) {
                rKarty.add(k);
            }
        }

        return rKarty;
    }

    @Override
    public List<Karta> filtrujPodleTypu(EnumSet<Typ> typy) {
        List<Karta> tKarty = new ArrayList<>();

        if (typy == null || typy.isEmpty()) {
            return new ArrayList<>(karty);
        }

        for (Karta k : karty) {

            if (typy.contains(k.getTyp())) {
                tKarty.add(k);
            }
        }

        return tKarty;
    }
}
