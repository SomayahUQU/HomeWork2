package bookcatalog.exceptions;

/**
 * Thrown when fewer than 2 command-line arguments are provided.
 */
public class InsufficientArgumentsException extends BookCatalogException {
    public InsufficientArgumentsException() {
        super("Insufficient arguments provided. Must provide catalog file and operation argument.");
    }
}
