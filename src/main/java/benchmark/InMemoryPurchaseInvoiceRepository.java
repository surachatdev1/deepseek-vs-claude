package benchmark;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryPurchaseInvoiceRepository implements PurchaseInvoiceRepository {
    private final ConcurrentHashMap<String, PurchaseInvoice> data = new ConcurrentHashMap<>();

    @Override
    public Optional<PurchaseInvoice> findById(String id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public void save(PurchaseInvoice invoice) {
        data.put(invoice.id(), invoice);
    }

    public void insert(PurchaseInvoice invoice) {
        data.put(invoice.id(), invoice);
    }
}
