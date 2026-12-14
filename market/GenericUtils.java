package shop;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public final class GenericUtils {
    private GenericUtils() {
    }

    public static double totalStockValue(Collection<? extends Product> products) {
        double sum = 0;
        for (Product p : products) {
            sum += p.getPrice() * p.getStock();
        }
        return sum;
    }

    public static <T extends Product> Optional<T> mostExpensive(Collection<? extends T> products) {
        T best = null;
        for (T p : products) {
            if (best == null || p.getPrice() > best.getPrice()) {
                best = p;
            }
        }
        return Optional.ofNullable(best);
    }

    public static <T> int copyMatching(Collection<? extends T> source, Collection<? super T> target,
                                       Predicate<? super T> filter) {
        int copied = 0;
        for (T item : source) {
            if (filter.test(item)) {
                target.add(item);
                copied++;
            }
        }
        return copied;
    }

    public static <T extends Product> void sortByPrice(List<T> list) {
        list.sort(Comparator.comparingDouble(Product::getPrice));
    }
}
