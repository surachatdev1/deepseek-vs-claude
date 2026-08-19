package benchmark;

public interface StockMovementRepository {
    void record(String invoiceId, String sku, int quantity);
    long countByInvoiceId(String invoiceId);
}
