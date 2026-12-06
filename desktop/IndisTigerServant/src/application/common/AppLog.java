package application.common;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class AppLog {

    private static final DateTimeFormatter TS
            = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private static final DateTimeFormatter LOG_DATE
            = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private AppLog() {
        // Utility class
    }

    /**
     * Writes a normal log message.Example: AppLog.log("User logged in: " +
     * username);
     *
     * @param message
     */
    public static synchronized void log(String message) {

        // Logging disabled
        if (!"Y".equalsIgnoreCase(Common.loggingEnableFlag)) {
            return;
        }

        try {
            Path logPath = getLogPath();
            Path directory = logPath.getParent();

            if (directory != null) {
                Files.createDirectories(directory);
            }

            String timestamp = LocalDateTime.now().format(TS);
            String threadName = Thread.currentThread().getName();
            String output = timestamp + " [" + threadName + "] " + message + System.lineSeparator();

            // Console
            System.out.print(output);

            // File
            Files.write(logPath, output.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (Exception e) {
            System.err.println("AppLog failure: " + e.getMessage());
        }
    }

    /**
     * Writes an error message along with the complete stack trace.Example:
     * AppLog.logError("Failed to save user", e);
     *
     * @param message
     * @param throwable
     */
    public static synchronized void logError(String message, Throwable throwable) {
        if (!"Y".equalsIgnoreCase(Common.loggingEnableFlag)) {
            return;
        }

        try {
            Path logPath = getLogPath();
            Path directory = logPath.getParent();
            if (directory != null) {
                Files.createDirectories(directory);
            }

            String timestamp = LocalDateTime.now().format(TS);
            String threadName = Thread.currentThread().getName();
            String stackTrace = getStackTrace(throwable);

            String output = timestamp + " [" + threadName + "] [ERROR] " + message
                    + System.lineSeparator() + stackTrace;

            // Console
            System.err.print(output);

            // File
            Files.write(logPath, output.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (Exception e) {
            System.err.println("AppLog failure: " + e.getMessage());
        }
    }

    private static Path getLogPath() {
        String date = LocalDateTime.now().format(LOG_DATE);
        return Paths.get(Common.loggingPath + File.separator
                + "log", date + ".log");
    }

    private static String getStackTrace(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        try (PrintWriter printWriter = new PrintWriter(stringWriter)) {
            throwable.printStackTrace(printWriter);
        }
        return stringWriter.toString();
    }
}
