package shop;

import java.io.Serializable;

public class ShopData implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Catalog catalog = new Catalog();
    private final Repository<Invoice, Integer> invoices = new Repository<>("Рахунок");
    private int invoiceCounter = 1;

    public Catalog getCatalog() {
        return catalog;
    }

    public Repository<Invoice, Integer> getInvoices() {
        return invoices;
    }

    public int nextInvoiceNumber() {
        return invoiceCounter++;
    }

    public void seed() {
        catalog.add(new Electronics(catalog.nextId(), "Смартфон X10", 12999.00, 15, 24));
        catalog.add(new Electronics(catalog.nextId(), "Ноутбук ProBook", 32500.00, 7, 36));
        catalog.add(new Electronics(catalog.nextId(), "Бездротові навушники", 2199.50, 30, 12));
        catalog.add(new Clothing(catalog.nextId(), "Футболка базова", 450.00, 50, "M"));
        catalog.add(new Clothing(catalog.nextId(), "Джинси класичні", 1350.00, 25, "L"));
        catalog.add(new Clothing(catalog.nextId(), "Куртка зимова", 3900.00, 10, "XL"));
        catalog.add(new Book(catalog.nextId(), "Кобзар", 320.00, 40, "Тарас Шевченко"));
        catalog.add(new Book(catalog.nextId(), "Тіні забутих предків", 210.00, 35, "Михайло Коцюбинський"));
    }
}
