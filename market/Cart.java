package shop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Cart {
    private final Map<Integer, CartItem> items = new LinkedHashMap<>();

    public Cart() {
    }

    private Cart(Cart source, boolean deep) {
        for (Map.Entry<Integer, CartItem> entry : source.items.entrySet()) {
            CartItem item = entry.getValue();
            items.put(entry.getKey(), deep ? new CartItem(item) : item);
        }
    }

    public Cart shallowCopy() {
        return new Cart(this, false);
    }

    public Cart deepCopy() {
        return new Cart(this, true);
    }

    public Optional<CartItem> findItem(int productId) {
        return Optional.ofNullable(items.get(productId));
    }

    public void add(Product product, int quantity) throws InsufficientStockException {
        if (quantity <= 0) {
            throw new InvalidInputException("кількість", quantity, "Кількість має бути більшою за нуль");
        }
        int already = findItem(product.getId()).map(CartItem::getQuantity).orElse(0);
        int available = product.getStatus().isOrderable() ? product.getStock() : 0;
        if (already + quantity > available) {
            throw new InsufficientStockException(product.getId(), product.getName(), already + quantity, available);
        }
        findItem(product.getId()).ifPresentOrElse(
                item -> item.addQuantity(quantity),
                () -> items.put(product.getId(), new CartItem(product, quantity)));
    }

    public boolean remove(int productId) {
        return items.remove(productId) != null;
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public double getTotal() {
        double sum = 0;
        for (CartItem item : items.values()) {
            sum += item.getSubtotal();
        }
        return sum;
    }
}
