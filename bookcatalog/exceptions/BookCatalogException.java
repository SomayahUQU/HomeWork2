package bookcatalog.exceptions;

/**
 * Base exception class for all book catalog errors.
 */
public class BookCatalogException extends Exception {
    /**
     * @param message the error message
     */
    public BookCatalogException(String message) {
        super(message);
    }
}