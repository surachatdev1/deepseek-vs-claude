package benchmark;

public record PurchaseInvoiceItem(String sku, int quantity) {
    public PurchaseInvoiceItem {
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku is required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
    }
}
