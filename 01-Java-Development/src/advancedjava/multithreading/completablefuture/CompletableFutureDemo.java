package advancedjava.multithreading.completablefuture;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CompletableFutureDemo {

    record Customer(String id, String name, String tier) {}
    record Transaction(String txId, double amount) {}
    record AccountSummary(Customer customer, List<Transaction> transactions, double totalSpent) {}

    private static final ExecutorService IO_EXECUTOR = Executors.newFixedThreadPool(4);

    public static void main(String[] args) {
        try {
            // 1. Fire-and-forget audit log using runAsync()
            CompletableFuture<Void> auditFuture = CompletableFuture.runAsync(
                    () -> log("Audit: Starting customer dashboard aggregation"),
                    IO_EXECUTOR
            );

            // 2. Fetch customer details & transaction history simultaneously
            CompletableFuture<Customer> customerFuture = fetchCustomerAsync("CUST-101");
            CompletableFuture<List<Transaction>> txFuture = fetchTransactionsAsync("CUST-101");

            // 3. Combine independent task results using thenCombine()
            CompletableFuture<AccountSummary> summaryFuture = customerFuture.thenCombine(
                    txFuture,
                    (customer, transactions) -> {
                        double total = transactions.stream().mapToDouble(Transaction::amount).sum();
                        return new AccountSummary(customer, transactions, total);
                    }
            );

            // 4. Multi-step workflow: thenCompose -> thenApplyAsync -> whenComplete -> thenAccept -> thenRun
            CompletableFuture<Void> workflow = summaryFuture
                    .thenCompose(CompletableFutureDemo::calculateRewardPointsAsync)
                    .thenApplyAsync(points -> "Reward Points Earned: " + points, IO_EXECUTOR)
                    .whenComplete((msg, ex) -> {
                        if (ex == null) {
                            log("Metric: Workflow succeeded");
                        }
                    })
                    .thenAccept(result -> log("Final Output -> " + result))
                    .thenRun(() -> log("Cleanup: Dashboard pipeline finished"));

            // Wait for audit and workflow using allOf()
            CompletableFuture.allOf(auditFuture, workflow).join();

            // 5. Demonstrate anyOf() (fastest mirror wins)
            CompletableFuture<Object> fastestMirror = CompletableFuture.anyOf(
                    fetchFromMirror("Primary-Server", 400),
                    fetchFromMirror("Backup-Server", 150)
            );
            log("Fastest response from: " + fastestMirror.join());

            // 6. Demonstrate exceptionally() and handle()
            demonstrateExceptionHandling();

        } finally {
            IO_EXECUTOR.shutdown();
        }
    }

    private static CompletableFuture<Customer> fetchCustomerAsync(String customerId) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(300);
            log("Fetched customer profile");
            return new Customer(customerId, "Aarav Sharma", "PLATINUM");
        }, IO_EXECUTOR);
    }

    private static CompletableFuture<List<Transaction>> fetchTransactionsAsync(String customerId) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(400);
            log("Fetched transaction history");
            return List.of(
                    new Transaction("TX-1", 2500.00),
                    new Transaction("TX-2", 1800.50)
            );
        }, IO_EXECUTOR);
    }

    private static CompletableFuture<Integer> calculateRewardPointsAsync(AccountSummary summary) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(200);
            int multiplier = "PLATINUM".equals(summary.customer().tier()) ? 2 : 1;
            return (int) (summary.totalSpent() / 100) * multiplier;
        }, IO_EXECUTOR);
    }

    private static CompletableFuture<String> fetchFromMirror(String serverName, int delayMs) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(delayMs);
            return serverName;
        }, IO_EXECUTOR);
    }

    private static void demonstrateExceptionHandling() {
        // exceptionally(): recovers with a fallback value
        String recovered = CompletableFuture.<String>supplyAsync(() -> {
                    throw new RuntimeException("Payment gateway timeout");
                }, IO_EXECUTOR)
                .exceptionally(ex -> {
                    log("Recovered in exceptionally(): " + ex.getCause().getMessage());
                    return "FALLBACK_STATUS_PENDING";
                })
                .join();
        log("Result after exceptionally(): " + recovered);

        // handle(): inspects both result and exception
        String handled = CompletableFuture.<Integer>supplyAsync(() -> {
                    throw new IllegalStateException("Invalid account state");
                }, IO_EXECUTOR)
                .handle((res, ex) -> {
                    if (ex != null) {
                        return "Handled error safely: " + ex.getCause().getMessage();
                    }
                    return "Success value: " + res;
                })
                .join();
        log("Result after handle(): " + handled);
    }

    private static void sleep(int millis) {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void log(String message) {
        System.out.printf("[%s] %s%n", Thread.currentThread().getName(), message);
    }
}
