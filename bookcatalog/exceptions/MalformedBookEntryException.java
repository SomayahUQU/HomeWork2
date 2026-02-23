package bookcatalog.exceptions;

/**
 * Thrown when a book entry has missing or invalid fields.
 */
public class MalformedBookEntryException extends BookCatalogException {
    /**
     * @param message description of what is malformed
     */
    public MalformedBookEntryException(String message) {
        super(message);
    }
}