package bookcatalog.exceptions;

/**
 * Thrown when a book has an invalid ISBN (not 13 digits).
 */
public class InvalidISBNException extends BookCatalogException {
    /**
     * @param isbn the invalid ISBN
     */
    public InvalidISBNException(String isbn) {
        super("Invalid ISBN: " + isbn);
    }
}