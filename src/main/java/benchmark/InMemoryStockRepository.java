package benchmark;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class InMemoryStockRepository implements StockRepository {
    private final ConcurrentHashMap<String, AtomicInteger> stock = new ConcurrentHashMap<>();

    @Override
    public void add(String sku, int quantity) {
        stock.computeIfAbsent(sku, ignored -> new AtomicInteger()).addAndGet(quantity);
    }

    @Override
    public int quantityOf(String sku) {
        AtomicInteger value = stock.get(sku);
        return value == null ? 0 : value.get();
    }
}
