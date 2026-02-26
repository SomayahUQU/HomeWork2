package bookcatalog;

import bookcatalog.exceptions.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Thread responsible for reading the catalog file and loading valid books.
 */
public class FileReaderThread extends Thread {

    private File catalogFile;
    private File errorLogFile;
    private ArrayList<Book> books;

    public int validRecords = 0;
    public int errorCount = 0;

    /**
     * @param catalogFile the catalog text file
     * @param errorLogFile the error log file
     * @param books shared list of books
     */
    public FileReaderThread(File catalogFile, File errorLogFile, ArrayList<Book> books) {
        this.catalogFile = catalogFile;
        this.errorLogFile = errorLogFile;
        this.books = books;
    }

    @Override
    public void run() {

        System.out.println("[FileReaderThread] Started reading catalog file...");

        try {
            // Create file if it does not exist
            if (!catalogFile.exists()) {
                catalogFile.createNewFile();
            }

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
                    System.out.println("Invalid catalog line: " + line + " -> " + e.getMessage());
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }

        System.out.println("[FileReaderThread] Finished reading catalog file.");
    }
}