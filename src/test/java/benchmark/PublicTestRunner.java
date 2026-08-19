package benchmark;

import java.util.List;

public final class PublicTestRunner {
    public static void main(String[] args) {
        normalSubmitPostsStockAndMovement();
        sequentialResubmitIsIdempotent();
        cancelledInvoiceIsRejected();
        System.out.println("PUBLIC TESTS PASSED");
    }

    private static void normalSubmitPostsStockAndMovement() {
        Fixture f = new Fixture();
        f.invoices.insert(new PurchaseInvoice("PI-1", List.of(
                new PurchaseInvoiceItem("SKU-A", 3),
                new PurchaseInvoiceItem("SKU-B", 2)), InvoiceStatus.DRAFT));

        f.service.submit("PI-1");

        assertEquals(3, f.stock.quantityOf("SKU-A"), "SKU-A stock");
        assertEquals(2, f.stock.quantityOf("SKU-B"), "SKU-B stock");
        assertEquals(2L, f.movements.countByInvoiceId("PI-1"), "movement count");
        assertEquals(InvoiceStatus.SUBMITTED,
                f.invoices.findById("PI-1").orElseThrow().status(), "status");
    }

    private static void sequentialResubmitIsIdempotent() {
        Fixture f = new Fixture();
        f.invoices.insert(new PurchaseInvoice("PI-2",
                List.of(new PurchaseInvoiceItem("SKU-A", 5)), InvoiceStatus.DRAFT));

        f.service.submit("PI-2");
        f.service.submit("PI-2");

        assertEquals(5, f.stock.quantityOf("SKU-A"), "stock after resubmit");
        assertEquals(1L, f.movements.countByInvoiceId("PI-2"), "movement count after resubmit");
    }

    private static void cancelledInvoiceIsRejected() {
        Fixture f = new Fixture();
        f.invoices.insert(new PurchaseInvoice("PI-3",
                List.of(new PurchaseInvoiceItem("SKU-A", 1)), InvoiceStatus.CANCELLED));

        boolean thrown = false;
        try {
            f.service.submit("PI-3");
        } catch (InvalidStatusException expected) {
            thrown = true;
        }
        assertTrue(thrown, "cancelled invoice must be rejected");
        assertEquals(0, f.stock.quantityOf("SKU-A"), "cancelled stock");
    }

    private static final class Fixture {
        final InMemoryPurchaseInvoiceRepository invoices = new InMemoryPurchaseInvoiceRepository();
        final InMemoryStockRepository stock = new InMemoryStockRepository();
        final InMemoryStockMovementRepository movements = new InMemoryStockMovementRepository();
        final PurchaseInvoiceService service = new PurchaseInvoiceService(invoices, stock, movements);
    }

    private static void assertTrue(boolean value, String message) {
        if (!value) throw new AssertionError(message);
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(message + ": expected=" + expected + ", actual=" + actual);
        }
    }
}
