package app;

import model.*;

import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        Kolekce kolekce = new KolekceImpl();

        kolekce.pridatKartu(new Karta("Black Lotus", Rarita.MYTHIC, 2, "1", Typ.ARTIFACT,"Alpha", 10000, LocalDate.of(2026,1,14) ));
        kolekce.pridatKartu(new Karta("Black Lotus", Rarita.MYTHIC, 1, "1",Typ.ARTIFACT,"Beta", 9000, LocalDate.of(2026,1,14) ));
        kolekce.pridatKartu(new Karta("Black Lotus", Rarita.MYTHIC, 2, "1",Typ.ARTIFACT,"Revised", 8000, LocalDate.of(2026,1,14) ));
        kolekce.pridatKartu(new Karta("Black Lotus", Rarita.MYTHIC, 3, "1",Typ.ARTIFACT,"Legends", 7500, LocalDate.of(2026,1,14) ));
        kolekce.pridatKartu(new Karta("Llanowar Elves", Rarita.COMMON, 4, "1{G}",Typ.CREATURE,"Alpha", 600, LocalDate.of(2026,1,14)));


        System.out.printf("V kolekci je aktualne: %d karet\nCelkova cena je pak %f", kolekce.getPocetKaret(), kolekce.getCelkovaCena() );
        System.out.println();

    }
}
