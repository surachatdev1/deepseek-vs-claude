package benchmark;

public interface StockRepository {
    void add(String sku, int quantity);
    int quantityOf(String sku);
}
