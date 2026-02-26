package bookcatalog;

import bookcatalog.exceptions.*;
import java.io.File;
import java.util.ArrayList;

public class LibraryBookTracker {

    public static void main(String[] args) {

        FileReaderThread fileThread = null;
        OperationAnalyzerThread opThread = null;

        // We keep these here so we can print them in finally even if an error happens early.
        int validRecords = 0;
        int searchResults = 0;
        int booksAdded = 0;
        int errorCount = 0;

        try {
            // 1) Check arguments (INSIDE try so finally always runs)
            if (args.length < 2) {
                throw new InsufficientArgumentsException();
            }

            String catalogFileName = args[0];
            String operationArg = args[1];

            // 2) Validate file name
            if (!catalogFileName.endsWith(".txt")) {
                throw new InvalidFileNameException(catalogFileName);
            }

            // 3) Prepare files
            File catalogFile = new File(catalogFileName);

            // Create parent directories if needed
            if (catalogFile.getParentFile() != null) {
                catalogFile.getParentFile().mkdirs();
            }

            // errors.log must be in SAME directory as catalog file
            File errorLogFile = new File(
                    (catalogFile.getParent() == null ? "." : catalogFile.getParent())
                            + File.separator + "errors.log"
            );

            // Shared list between threads
            ArrayList<Book> books = new ArrayList<>();

            // 4) Thread 1: read file
            fileThread = new FileReaderThread(catalogFile, errorLogFile, books);
            fileThread.start();
            fileThread.join(); // WAIT thread 1 finishes completely

            // 5) Thread 2: analyze operation
            opThread = new OperationAnalyzerThread(operationArg, books, catalogFile, errorLogFile);
            opThread.start();
            opThread.join(); // WAIT thread 2 finishes completely

            // 6) Pull statistics from threads
            validRecords = fileThread.validRecords;
            errorCount = fileThread.errorCount + opThread.errorCount;
            searchResults = opThread.searchResults;
            booksAdded = opThread.booksAdded;

        } catch (BookCatalogException e) {
            // Custom exceptions
            System.out.println(e.getMessage());

            // If you want to count argument/file-name errors too:
            errorCount++;

        } catch (InterruptedException e) {
            // join() interrupted
            System.out.println("Thread interrupted: " + e.getMessage());
            errorCount++;

        } finally {
            System.out.println("\n--- Statistics ---");
            System.out.println("Valid records processed: " + validRecords);
            System.out.println("Search results: " + searchResults);
            System.out.println("Books added: " + booksAdded);
            System.out.println("Errors encountered: " + errorCount);

            // Mandatory final message (MUST always print)
            System.out.println("\nThank you for using the Library Book Tracker.");
        }
    }
}