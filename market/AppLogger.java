package shop;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public final class AppLogger {
    private static final Path LOG_FILE = Path.of("errors.log");

    private AppLogger() {
    }

    public static void error(String message, Throwable cause) {
        String details = cause == null ? "" : " | " + cause.getClass().getSimpleName() + ": " + cause.getMessage();
        String line = LocalDateTime.now() + " ERROR " + message + details;
        try (BufferedWriter writer = Files.newBufferedWriter(LOG_FILE, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Не вдалося записати в журнал помилок: " + e.getMessage());
            System.err.println(line);
        }
    }
}
