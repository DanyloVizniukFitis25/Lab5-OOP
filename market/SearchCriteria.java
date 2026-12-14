package shop;

public record SearchCriteria(String text, double minPrice, double maxPrice) {
    public SearchCriteria {
        text = text == null ? "" : text.trim().toLowerCase();
        if (minPrice < 0) {
            throw new InvalidInputException("мінімальна ціна", minPrice, "Мінімальна ціна не може бути від'ємною");
        }
        if (maxPrice < minPrice) {
            throw new InvalidInputException("максимальна ціна", maxPrice, "Максимальна ціна менша за мінімальну");
        }
    }

    public static SearchCriteria any() {
        return new SearchCriteria("", 0, Double.MAX_VALUE);
    }

    public boolean matches(Product product) {
        boolean textMatches = text.isEmpty()
                || product.getName().toLowerCase().contains(text)
                || product.getSpecificValue().toLowerCase().contains(text)
                || product.getCategory().toLowerCase().contains(text);
        return textMatches && product.getPrice() >= minPrice && product.getPrice() <= maxPrice;
    }
}
