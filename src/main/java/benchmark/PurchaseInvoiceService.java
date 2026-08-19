package benchmark;

public final class PurchaseInvoiceService {
    private final PurchaseInvoiceRepository invoiceRepository;
    private final StockRepository stockRepository;
    private final StockMovementRepository movementRepository;

    public PurchaseInvoiceService(
            PurchaseInvoiceRepository invoiceRepository,
            StockRepository stockRepository,
            StockMovementRepository movementRepository) {
        this.invoiceRepository = invoiceRepository;
        this.stockRepository = stockRepository;
        this.movementRepository = movementRepository;
    }

    public void submit(String invoiceId) {
        PurchaseInvoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new InvoiceNotFoundException(invoiceId));

        if (invoice.status() == InvoiceStatus.SUBMITTED) {
            return;
        }
        if (invoice.status() != InvoiceStatus.DRAFT) {
            throw new InvalidStatusException("Only DRAFT invoice can be submitted");
        }

        // BUG: check-then-act is not atomic. Concurrent calls can both observe DRAFT
        // and post the same stock before either call changes the status.
        for (PurchaseInvoiceItem item : invoice.items()) {
            stockRepository.add(item.sku(), item.quantity());
            movementRepository.record(invoice.id(), item.sku(), item.quantity());
        }

        invoice.setStatus(InvoiceStatus.SUBMITTED);
        invoiceRepository.save(invoice);
    }
}
