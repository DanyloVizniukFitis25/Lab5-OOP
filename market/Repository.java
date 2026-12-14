package shop;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public class Repository<T extends Identifiable<ID>, ID> implements Serializable {
    private static final long serialVersionUID = 3L;

    private final String entityName;
    private final Map<ID, T> items = new LinkedHashMap<>();

    public Repository(String entityName) {
        this.entityName = entityName;
    }

    public void save(T entity) {
        if (entity == null) {
            throw new InvalidInputException("сутність", null, "Не можна зберегти порожній об'єкт");
        }
        items.put(entity.getId(), entity);
    }

    public Optional<T> findById(ID id) {
        return Optional.ofNullable(items.get(id));
    }

    public T getById(ID id) throws EntityNotFoundException {
        return findById(id).orElseThrow(() -> new EntityNotFoundException(entityName, id));
    }

    public Optional<T> deleteById(ID id) {
        return Optional.ofNullable(items.remove(id));
    }

    public Optional<T> findFirst(Predicate<? super T> filter) {
        for (T item : items.values()) {
            if (filter.test(item)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public List<T> findAll() {
        return new ArrayList<>(items.values());
    }

    public List<T> findAll(Predicate<? super T> filter) {
        List<T> result = new ArrayList<>();
        for (T item : items.values()) {
            if (filter.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public int count() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
