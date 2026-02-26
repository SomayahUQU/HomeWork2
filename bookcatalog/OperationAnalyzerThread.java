package bookcatalog;

import bookcatalog.exceptions.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Thread responsible for analyzing and executing the operation argument.
 */
public class OperationAnalyzerThread extends Thread {

    private String operationArg;
    private ArrayList<Book> books;
    private File catalogFile;
    private File errorLogFile;

    public int searchResults = 0;
    public int booksAdded = 0;
    public int errorCount = 0;

    public OperationAnalyzerThread(String operationArg,
            ArrayList<Book> books,
            File catalogFile,
            File errorLogFile) {
        this.operationArg = operationArg;
        this.books = books;
        this.catalogFile = catalogFile;
        this.errorLogFile = errorLogFile;
    }

    @Override
    public void run() {

        System.out.println("[OperationAnalyzerThread] Started processing operation...");

        try {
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
                    printHeader();
                    found.printBook();
                    System.out
                            .println("-------------------------------------------------------------------------------");
                    searchResults = 1;
                }
            } else if (operationArg.split(":").length == 4) {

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
                books.add(newBook);

                printHeader();
                newBook.printBook();
                System.out.println("-------------------------------------------------------------------------------");
            } else {

                boolean headerPrinted = false;

                for (Book b : books) {
                    if (b.getTitle().toLowerCase()
                            .contains(operationArg.toLowerCase())) {

                        if (!headerPrinted) {
                            printHeader();
                            headerPrinted = true;
                        }

                        b.printBook();
                        searchResults++;
                    }
                }

                if (headerPrinted) {
                    System.out
                            .println("-------------------------------------------------------------------------------");
                }
            }

        } catch (BookCatalogException e) {
            errorCount++;
            ErrorLogger.log(errorLogFile.getPath(), operationArg, e);
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            errorCount++;
            ErrorLogger.log(errorLogFile.getPath(), operationArg, e);
            System.out.println("File error: " + e.getMessage());
        }

        System.out.println("[OperationAnalyzerThread] Finished processing operation.");
    }

    private void printHeader() {
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("%-30s %-20s %-15s %-5s\n",
                "Title", "Author", "Isbn", "Copies");
    }
}