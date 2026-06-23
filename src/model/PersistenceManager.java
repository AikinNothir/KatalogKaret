package model;

/**
 * Rozhrani pro persistenci dat
 */
public interface PersistenceManager {
    /**
     * ulozi vsechny pridane karty
     * @param kolekce
     * @throws PersistenceException
     */
    void ulozVse(Kolekce kolekce) throws PersistenceException;

    /**
     * nacte vsechny polozky do knihovny
     * @return
     * @throws PersistenceException
     */
    Kolekce nactiVse() throws PersistenceException;
}
