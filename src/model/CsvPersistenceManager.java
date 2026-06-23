package model;

import java.io.*;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CsvPersistenceManager implements PersistenceManager {
    private String fileName;
    private Kolekce kolekce;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public CsvPersistenceManager(String fileName) {
        this.fileName = fileName;
        this.kolekce = kolekce;
    }

    @Override
    public void ulozVse(Kolekce kolekce) throws PersistenceException {
        try (PrintWriter out = new PrintWriter(new FileOutputStream(fileName))) {

            for(Karta k : kolekce.getKarty()){
                out.printf("%s;%s;%d;%s;%s;%s;%.2f;%s%n",
                        k.getNazev(),
                        k.getRarita(),
                        k.getMnozstvi(),
                        k.getMana(),
                        k.getTyp(),
                        k.getEdice(),
                        k.getCena(),
                        k.getDatum().format(formatter)
                );
            };

        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new PersistenceException("Chyba pri zapisu souboru "+fileName, e);
        }
    }

    @Override
    public Kolekce nactiVse() throws PersistenceException {
        Kolekce kolekce = new KolekceImpl();

        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = in.readLine()) != null) {

                String[] data = line.split(";");

                Karta k = new Karta(
                        data[0],
                        Rarita.valueOf(data[1]),
                        Integer.parseInt(data[2]),
                        data[3],
                        Typ.valueOf(data[4]),
                        data[5],
                        Double.parseDouble(data[6].replace(",", ".")),
                        LocalDate.parse(data[7], formatter)
                );
                kolekce.pridatKartu(k);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new PersistenceException("Soubor se nepodarilo otevrit", e);
        } catch (IOException e) {
            throw new PersistenceException("Chyba pri cteni souboru", e);
        } catch (DateTimeParseException e) {
            throw new PersistenceException("Chybny format data", e);
        }

        return kolekce;
    }
}
