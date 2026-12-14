package shop;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public final class DataStorage {
    private DataStorage() {
    }

    public static void save(ShopData data, Path path) throws StorageException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(path))) {
            out.writeObject(data);
        } catch (IOException e) {
            throw new StorageException(path, "Не вдалося зберегти дані", e);
        }
    }

    public static Optional<ShopData> load(Path path) throws StorageException {
        if (!Files.exists(path)) {
            return Optional.empty();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            return Optional.of((ShopData) in.readObject());
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new StorageException(path, "Не вдалося прочитати дані", e);
        }
    }

    public static void writeInvoice(Invoice invoice, Path directory) throws StorageException {
        Path file = directory.resolve(String.format("invoice_%05d.txt", invoice.getNumber()));
        try {
            Files.createDirectories(directory);
            Files.writeString(file, invoice.format());
        } catch (IOException e) {
            throw new StorageException(file, "Не вдалося записати рахунок", e);
        }
    }
}
