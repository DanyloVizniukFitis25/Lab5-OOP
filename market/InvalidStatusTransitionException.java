package shop;

public class InvalidStatusTransitionException extends ShopException {
    private static final long serialVersionUID = 3L;

    private final OrderStatus from;
    private final OrderStatus to;

    public InvalidStatusTransitionException(OrderStatus from, OrderStatus to) {
        super("Неможливий перехід зі статусу \"" + from.getLabel() + "\" у \"" + to.getLabel() + "\"");
        this.from = from;
        this.to = to;
    }

    public OrderStatus getFrom() {
        return from;
    }

    public OrderStatus getTo() {
        return to;
    }
}
