package model;

import java.util.EnumSet;
import java.util.List;

/**
 * rozhrani pro evidenci karet v kolekci - pridavani odebirani karet smazani karet
 */
public interface Kolekce {
    /**
     * prida kartu
     * @param karta je karta, ktera bude pridana do kolekce
     */
    void pridatKartu(Karta karta);

    /**
     * odebere kartu
     * @param karta - odebirana karta
     */
    void odebratKartu(Karta karta);

    /**
     * vrati vsechny karty v kolekci
     * @return seznam polozek
     */
    List<Karta> getKarty();

    /**
     * najdi jednu konkretni kartu
     * @param nazev - karta kterou chci najit
     * @return karta
     */
    Karta najdiKartu(String nazev);

    /**
     * Vraci celkovou cenu kolekce
     * @return celkova cena v Kc
     */
    double getCelkovaCena();

    /**
     * kolik je celkove v kolekci karet
     * @return pocet karet v celem cisle
     */
    int getPocetKaret();

    /**
     * Filtruje karty podle rarity
     * @param rarity
     * @return karty s danou raritou
     */
    List<Karta> filtrujPodleRarity(EnumSet<Rarita> rarity);

    /**
     * Filtruje karty podle typu
     * @param typy
     * @return karty s danym typem
     */
    List<Karta> filtrujPodleTypu(EnumSet<Typ> typy);
}
