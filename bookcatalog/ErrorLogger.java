package bookcatalog;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Responsible for logging errors to a file with timestamp.
 */
public class ErrorLogger {

    /**
     * Logs an error message to the specified log file.
     *
     * @param filePath      the path to errors.log file
     * @param offendingText the line or input that caused the error
     * @param e             the exception thrown
     */
    public static void log(String filePath, String offendingText, Exception e) {
        try (FileWriter fw = new FileWriter(filePath, true)) { // append mode
            LocalDateTime now = LocalDateTime.now();
            String timestamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            fw.write("[" + timestamp + "] INVALID: \"" + offendingText + "\" - "
                    + e.getClass().getSimpleName() + ": " + e.getMessage() + "\n");
        } catch (IOException io) {
            System.out.println("Cannot write to error log: " + io.getMessage());
        }
    }
}