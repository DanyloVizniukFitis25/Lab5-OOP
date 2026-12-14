package shop;

public final class ProductFactory {
    private ProductFactory() {
    }

    public static Product create(int type, int id, String name, double price, int stock, String specific) {
        return switch (type) {
            case 1 -> new Electronics(id, name, price, stock, Parsers.parseInt("гарантія", specific));
            case 2 -> new Clothing(id, name, price, stock, specific);
            case 3 -> new Book(id, name, price, stock, specific);
            default -> throw new InvalidInputException("категорія", type, "Невідома категорія: " + type);
        };
    }

    public static String specificLabel(int type) {
        return switch (type) {
            case 1 -> "Гарантія (міс.)";
            case 2 -> "Розмір";
            case 3 -> "Автор";
            default -> throw new InvalidInputException("категорія", type, "Невідома категорія: " + type);
        };
    }
}
