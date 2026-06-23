package model;

import java.time.LocalDate;

/**
 * Karta, ktera bude pridavana do kolekce
 * Nazev
 */
public class Karta {
    private String nazev;
    private int mnozstvi;
    private Rarita rarita;
    private String mana;
    private Typ typ;
    private String edice;
    private double cena;
    private LocalDate datum;

    public Karta() {}

    public Karta(String nazev, Rarita rarita, int mnozstvi, String mana, Typ typ, String edice, double cena, LocalDate datum) {
        this.nazev = nazev;
        this.mnozstvi = mnozstvi;
        this.rarita = rarita;
        this.mana = mana;
        this.typ = typ;
        this.edice = edice;
        this.cena = cena;
        this.datum = datum;
    }

    public String getNazev() { return nazev; }
    public int getMnozstvi() { return mnozstvi; }
    public Rarita getRarita() { return rarita; }
    public String getMana() { return mana; }
    public Typ getTyp() { return typ; }
    public String getEdice() { return edice; }
    public double getCena() { return cena; }
    public LocalDate getDatum() { return datum; }

    public void setNazev(String nazev) { this.nazev = nazev; }
    public void setMnozstvi(int mnozstvi) { this.mnozstvi = mnozstvi; }
    public void setRarita(Rarita rarita) { this.rarita = rarita; }
    public void setMana(String mana) { this.mana = mana; }
    public void setTyp(Typ typ) { this.typ = typ; }
    public void setEdice(String edice) { this.edice = edice; }
    public void setCena(double cena) { this.cena = cena; }
    public void setDatum(LocalDate datum) { this.datum = datum; }
}