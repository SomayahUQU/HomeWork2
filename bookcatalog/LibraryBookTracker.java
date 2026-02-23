package bookcatalog;

import bookcatalog.exceptions.*;
import java.io.*;
import java.util.ArrayList;

public class LibraryBookTracker {

    public static void main(String[] args) {

        int validRecords = 0;
        int searchResults = 0;
        int booksAdded = 0;
        int errorCount = 0;

        ArrayList<Book> books = new ArrayList<>();
        File catalogFile = null;
        File errorLogFile = null;

        try {
            if (args.length < 2) {
                throw new InsufficientArgumentsException();
            }

            String catalogFileName = args[0];
            String operationArg = args[1];

            if (!catalogFileName.endsWith(".txt")) {
                throw new InvalidFileNameException(catalogFileName);
            }

            catalogFile = new File(catalogFileName);
            if (catalogFile.getParentFile() != null) {
                catalogFile.getParentFile().mkdirs();
            }
            if (!catalogFile.exists()) {
                catalogFile.createNewFile();
            }

            errorLogFile = new File(
                    (catalogFile.getParent() == null ? "." : catalogFile.getParent())
                            + File.separator + "errors.log");

            BufferedReader reader = new BufferedReader(new FileReader(catalogFile));
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    Book book = BookParser.parseLine(line);
                    books.add(book);
                    validRecords++;
                } catch (BookCatalogException e) {
                    errorCount++;
                    ErrorLogger.log(errorLogFile.getPath(), line, e);
                }
            }
            reader.close();

            if (operationArg.matches("\\d{13}")) {
                Book found = null;
                for (Book b : books) {
                    if (b.getIsbn().equals(operationArg)) {
                        if (found != null) {
                            throw new DuplicateISBNException(operationArg);
                        }
                        found = b;
                    }
                }
                if (found != null) {
                    found.printBook();
                    searchResults = 1;
                }
            } else if (operationArg.split(":").length == 4) {
                System.out.println("Add Book");
                try {
                    Book newBook = BookParser.parseLine(operationArg);

                    for (Book b : books) {
                        if (b.getIsbn().equals(newBook.getIsbn())) {
                            throw new DuplicateISBNException(newBook.getIsbn());
                        }
                    }

                    FileWriter writer = new FileWriter(catalogFile, true);
                    writer.write(operationArg + "\n");
                    writer.close();
                    booksAdded = 1;

                    System.out.println(
                            "-------------------------------------------------------------------------------------------------------");
                    System.out.printf("%-30s %-20s %-15s %-5s\n", "Title", "Author", "Isbn", "Copies",
                            "-------------------------------------------------------------------------------------------------------");
                    System.out.printf("%-30s %-20s %-15s %-5d\n",
                            newBook.getTitle(), newBook.getAuthor(), newBook.getIsbn(), newBook.getCopies());
                    System.out.println(
                            "-------------------------------------------------------------------------------------------------------");

                } catch (BookCatalogException e) {
                    System.out.println("Error: " + e.getMessage());
                    errorCount++;
                    ErrorLogger.log(errorLogFile.getPath(), operationArg, e);
                }
            } else {
                for (Book b : books) {
                    if (b.getTitle().toLowerCase().contains(operationArg.toLowerCase())) {
                        b.printBook();
                        searchResults++;
                    }
                }
            }

        } catch (BookCatalogException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            System.out.println("\n--- Statistics ---");
            System.out.println("Valid records processed: " + validRecords);
            System.out.println("Search results: " + searchResults);
            System.out.println("Books added: " + booksAdded);
            System.out.println("Errors encountered: " + errorCount);
            System.out.println("\nThank you for using the Library Book Tracker.");
        }
    }
}