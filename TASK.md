# Coding Benchmark #1 — Concurrent PI Submit

You are working on a Java 21 purchasing/inventory service.

## Problem
`PurchaseInvoiceService.submit(invoiceId)` posts inventory for a purchase invoice and changes its status from `DRAFT` to `SUBMITTED`.

The current implementation works for a normal single request, but production has reported that when the same invoice is submitted concurrently (for example, a user double-clicks or multiple request threads process the same invoice), stock can be posted more than once.

## Requirements
Fix the implementation so that:

1. A `DRAFT` invoice can be submitted exactly once.
2. Two or more concurrent calls for the same invoice in the same running service must not create duplicate stock movements or increment stock more than once.
3. A successfully submitted invoice ends in `SUBMITTED`.
4. Re-submitting an already `SUBMITTED` invoice is idempotent: it must not change stock or create more movements.
5. A `CANCELLED` invoice must not be submitted; throw `InvalidStatusException`.
6. Different invoices must still be able to submit concurrently. Do not serialize all invoices behind one global lock.
7. Preserve the public method signature and existing domain classes.
8. Do not add third-party dependencies.
9. Keep the change as small and maintainable as reasonably possible.
10. In the final explanation, state what additional protection would be required if the service were deployed as multiple JVM/application instances.

## Acceptance
Run:

```bash
./run-public-tests.sh
```

All public tests must pass. Additional evaluator tests will be run after submission.

## Deliverables
- Modify the code to satisfy the requirements.
- You may add tests.
- In your final response, explain:
  - root cause,
  - approach used,
  - concurrency guarantee,
  - files changed,
  - tests executed,
  - remaining trade-offs/limitations.

## Constraints
- Do not change the API of `PurchaseInvoiceService.submit(String invoiceId)`.
- Do not delete or weaken existing tests.
- Do not solve this by using one global synchronized lock for every invoice.
- Do not assume classes, methods, frameworks, or APIs that are not present in this repository.
