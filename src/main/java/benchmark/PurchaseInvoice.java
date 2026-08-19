package benchmark;

import java.util.List;

public final class PurchaseInvoice {
    private final String id;
    private final List<PurchaseInvoiceItem> items;
    private volatile InvoiceStatus status;

    public PurchaseInvoice(String id, List<PurchaseInvoiceItem> items, InvoiceStatus status) {
        this.id = id;
        this.items = List.copyOf(items);
        this.status = status;
    }

    public String id() { return id; }
    public List<PurchaseInvoiceItem> items() { return items; }
    public InvoiceStatus status() { return status; }
    public void setStatus(InvoiceStatus status) { this.status = status; }
}
