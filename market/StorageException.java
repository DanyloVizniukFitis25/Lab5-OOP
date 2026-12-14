package shop;

import java.nio.file.Path;

public class StorageException extends ShopException {
    private static final long serialVersionUID = 3L;

    private final String path;

    public StorageException(Path path, String message, Throwable cause) {
        super(message + ": " + path + " (" + cause.getMessage() + ")", cause);
        this.path = path.toString();
    }

    public String getPath() {
        return path;
    }
}
