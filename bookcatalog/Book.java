package bookcatalog;

/**
 * Represents a single book in the catalog.
 */
public class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies;

    /**
     * Constructor to create a new Book object.
     *
     * @param title  the title of the book, non-empty
     * @param author the author of the book, non-empty
     * @param isbn   the 13-digit ISBN
     * @param copies the number of copies, positive integer
     */
    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
    }

    /**
     * @return the book's title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return the book's author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * @return the book's ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * @return the number of copies
     */
    public int getCopies() {
        return copies;
    }

    /**
     * Prints book details in formatted columns.
     */
    public void printBook() {
        System.out.printf("%-30s %-20s %-15s %5d\n", title, author, isbn, copies);
    }
}