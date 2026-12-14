package shop;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        ShopData data;
        try {
            data = DataStorage.load(Path.of("shop_data.ser")).orElseGet(Main::createSeededData);
        } catch (StorageException e) {
            AppLogger.error("Завантаження даних", e);
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Створюється новий магазин із початковими товарами");
            data = createSeededData();
        }
        new ConsoleUI(scanner, data).run();
    }

    private static ShopData createSeededData() {
        ShopData data = new ShopData();
        data.seed();
        return data;
    }
}
