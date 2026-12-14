package shop;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Invoice implements Serializable, Identifiable<Integer> {
    private static final long serialVersionUID = 3L;
    private static final double VAT_RATE = 0.20;

    private final int number;
    private final String customerName;
    private final LocalDateTime createdAt;
    private final List<InvoiceLine> lines;
    private OrderStatus status = OrderStatus.NEW;

    public Invoice(int number, String customerName, List<InvoiceLine> lines) {
        this.number = number;
        this.customerName = customerName;
        this.createdAt = LocalDateTime.now();
        this.lines = new ArrayList<>(lines);
    }

    public int getNumber() {
        return number;
    }

    @Override
    public Integer getId() {
        return number;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<InvoiceLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public void changeStatus(OrderStatus next) throws InvalidStatusTransitionException {
        if (!status.canTransitionTo(next)) {
            throw new InvalidStatusTransitionException(status, next);
        }
        status = next;
    }

    public int getUnits() {
        int sum = 0;
        for (InvoiceLine line : lines) {
            sum += line.getQuantity();
        }
        return sum;
    }

    public double getSubtotal() {
        double sum = 0;
        for (InvoiceLine line : lines) {
            sum += line.getAmount();
        }
        return sum;
    }

    public double getVat() {
        return getSubtotal() * VAT_RATE;
    }

    public double getTotal() {
        return getSubtotal() + getVat();
    }

    public String format() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        String separator = "-".repeat(78);
        sb.append("=".repeat(78)).append('\n');
        sb.append(String.format("РАХУНОК-ФАКТУРА №%05d%n", number));
        sb.append("Дата: ").append(createdAt.format(formatter)).append('\n');
        sb.append("Покупець: ").append(customerName).append('\n');
        sb.append("Статус: ").append(status.getLabel()).append('\n');
        sb.append(separator).append('\n');
        sb.append(String.format("%-24s %5s %11s %8s %10s %12s%n", "Товар", "К-сть", "Ціна", "Знижка", "Доставка", "Сума"));
        sb.append(separator).append('\n');
        for (InvoiceLine line : lines) {
            sb.append(String.format("%-24s %5d %11.2f %7.0f%% %10.2f %12.2f%n",
                    line.getName(), line.getQuantity(), line.getUnitPrice(),
                    line.getDiscountRate() * 100, line.getShipping(), line.getAmount()));
        }
        sb.append(separator).append('\n');
        sb.append(String.format("%-64s %12.2f%n", "Сума без ПДВ (з доставкою):", getSubtotal()));
        sb.append(String.format("%-64s %12.2f%n", "ПДВ (20%):", getVat()));
        sb.append(String.format("%-64s %12.2f%n", "ДО СПЛАТИ:", getTotal()));
        sb.append("=".repeat(78)).append('\n');
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return number == ((Invoice) o).number;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(number);
    }

    @Override
    public String toString() {
        return String.format("Рахунок №%05d [%s] %s, %.2f грн", number, status.getLabel(), customerName, getTotal());
    }
}
