package model;

/**
 * vyjimka pri ukladani a nacitani dat
 */
public class PersistenceException extends Exception {
    public PersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
