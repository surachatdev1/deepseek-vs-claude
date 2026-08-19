package benchmark;

import java.util.Optional;

public interface PurchaseInvoiceRepository {
    Optional<PurchaseInvoice> findById(String id);
    void save(PurchaseInvoice invoice);
}
