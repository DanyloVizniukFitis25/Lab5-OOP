package shop;

public final class Parsers {
    private Parsers() {
    }

    public static int parseInt(String field, String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new InvalidInputException(field, text,
                    "Поле \"" + field + "\" має бути цілим числом, отримано: \"" + text + "\"");
        }
    }

    public static double parseDouble(String field, String text) {
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException | NullPointerException e) {
            throw new InvalidInputException(field, text,
                    "Поле \"" + field + "\" має бути числом, отримано: \"" + text + "\"");
        }
    }
}
