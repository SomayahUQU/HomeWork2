package bookcatalog.exceptions;

/**
 * Thrown when the catalog file name does not end with .txt
 */
public class InvalidFileNameException extends BookCatalogException {
    /**
     * @param fileName the invalid file name
     */
    public InvalidFileNameException(String fileName) {
        super("Invalid file name: " + fileName + " (must end with .txt)");
    }
}