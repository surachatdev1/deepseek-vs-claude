package benchmark;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class InMemoryStockMovementRepository implements StockMovementRepository {
    public record Movement(String invoiceId, String sku, int quantity) {}

    private final List<Movement> movements = new CopyOnWriteArrayList<>();

    @Override
    public void record(String invoiceId, String sku, int quantity) {
        movements.add(new Movement(invoiceId, sku, quantity));
    }

    @Override
    public long countByInvoiceId(String invoiceId) {
        return movements.stream().filter(m -> m.invoiceId().equals(invoiceId)).count();
    }
}
