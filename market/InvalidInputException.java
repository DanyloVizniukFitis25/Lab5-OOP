package shop;

public class InvalidInputException extends IllegalArgumentException {
    private static final long serialVersionUID = 3L;

    private final String field;
    private final transient Object value;

    public InvalidInputException(String field, Object value, String message) {
        super(message);
        this.field = field;
        this.value = value;
    }

    public String getField() {
        return field;
    }

    public Object getValue() {
        return value;
    }
}
