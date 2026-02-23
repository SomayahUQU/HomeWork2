package bookcatalog;

import bookcatalog.exceptions.*;

/**
 * Responsible for parsing a line of text into a Book object and validating it.
 */
public class BookParser {

    /**
     * Parses a line from the catalog file and creates a Book object.
     *
     * @param line the line from catalog (format: title:author:isbn:copies)
     * @return a Book object if the line is valid
     * @throws BookCatalogException if any field is invalid
     */
    public static Book parseLine(String line) throws BookCatalogException {
        String[] parts = line.split(":");
        if (parts.length != 4) {
            throw new MalformedBookEntryException("Line does not have 4 fields");
        }

        String title = parts[0].trim();
        String author = parts[1].trim();
        String isbn = parts[2].trim();
        String copiesStr = parts[3].trim();

        if (title.isEmpty()) {
            throw new MalformedBookEntryException("Title is empty");
        }
        if (author.isEmpty()) {
            throw new MalformedBookEntryException("Author is empty");
        }
        if (!isbn.matches("\\d{13}")) {
            throw new InvalidISBNException(isbn);
        }

        int copies;
        try {
            copies = Integer.parseInt(copiesStr);
            if (copies <= 0) {
                throw new MalformedBookEntryException("Copies must be positive");
            }
        } catch (NumberFormatException e) {
            throw new MalformedBookEntryException("Copies is not a valid integer");
        }

        return new Book(title, author, isbn, copies);
    }
}