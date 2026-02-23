package bookcatalog.exceptions;

/**
 * Thrown when duplicate ISBNs are found in catalog.
 */
public class DuplicateISBNException extends BookCatalogException {
    /**
     * @param isbn the duplicate ISBN
     */
    public DuplicateISBNException(String isbn) {
        super("Duplicate ISBN found: " + isbn);
    }
}