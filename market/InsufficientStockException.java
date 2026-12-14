package shop;

public class InsufficientStockException extends ShopException {
    private static final long serialVersionUID = 3L;

    private final int productId;
    private final String productName;
    private final int requested;
    private final int available;

    public InsufficientStockException(int productId, String productName, int requested, int available) {
        super("Недостатньо товару \"" + productName + "\" (ID " + productId + "): потрібно "
                + requested + ", доступно " + available);
        this.productId = productId;
        this.productName = productName;
        this.requested = requested;
        this.available = available;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getRequested() {
        return requested;
    }

    public int getAvailable() {
        return available;
    }
}
