package shop;

public class ShopException extends Exception {
    private static final long serialVersionUID = 3L;

    public ShopException(String message) {
        super(message);
    }

    public ShopException(String message, Throwable cause) {
        super(message, cause);
    }
}
