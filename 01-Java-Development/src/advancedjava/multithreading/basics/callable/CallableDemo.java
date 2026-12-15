package advancedjava.multithreading.basics.callable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;


// Custom domain object returned by Callable
class TransactionResult {
    private final String transactionId;
    private final double amount;
    private final String status;

    public TransactionResult(String transactionId, double amount, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    @Override
    public String toString() {
        return "TransactionResult{id='" + transactionId + "', amount=" + amount + ", status='" + status + "'}";
    }
}

// 1. Implementing Callable via a dedicated class
class PaymentProcessorTask implements Callable<TransactionResult> {
    private final String txnId;
    private final double amount;

    public PaymentProcessorTask(String txnId, double amount) {
        this.txnId = txnId;
        this.amount = amount;
    }

    @Override
    public TransactionResult call() throws Exception {
        System.out.println("Processing " + txnId + " on " + Thread.currentThread().getName());
        Thread.sleep(500); // Simulate network/database latency

        // 4. Throwing a checked exception directly from call()
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid transaction amount for " + txnId + ": " + amount);
        }

        return new TransactionResult(txnId, amount, "SUCCESS");
    }
}

public class CallableDemo {
    public static void main(String[] args) {
        // Preview: Create a fixed thread pool of 3 worker threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            // --- Practical 1: Single Callable returning a TransactionResult ---
            System.out.println("=== 1. Single Callable Task ===");
            Callable<TransactionResult> singleTask = new PaymentProcessorTask("TXN-101", 2500.00);
            Future<TransactionResult> singleFuture = executor.submit(singleTask);

            // Blocks until TXN-101 finishes and returns TransactionResult
            TransactionResult singleResult = singleFuture.get();
            System.out.println("Received: " + singleResult);

            // --- Practical 2: Return values from multiple Callable tasks ---
            System.out.println("\n=== 2. Multiple Callable Tasks ===");
            List<Callable<TransactionResult>> batchTasks = List.of(
                    new PaymentProcessorTask("TXN-102", 1200.50),
                    // Lambda implementation of Callable
                    () -> {
                        Thread.sleep(300);
                        return new TransactionResult("TXN-103", 499.99, "SUCCESS");
                    },
                    new PaymentProcessorTask("TXN-104", 8900.00)
            );

            List<Future<TransactionResult>> futures = new ArrayList<>();
            for (Callable<TransactionResult> task : batchTasks) {
                futures.add(executor.submit(task));
            }

            // Retrieve results from all Futures
            for (Future<TransactionResult> future : futures) {
                System.out.println("Batch Result: " + future.get());
            }

            // --- Practical 3: Handle exceptions from Callable ---
            System.out.println("\n=== 3. Exception Handling in Callable ===");
            Callable<TransactionResult> failingTask = new PaymentProcessorTask("TXN-ERR", -50.00);
            Future<TransactionResult> failingFuture = executor.submit(failingTask);

            try {
                // Exception is not thrown at submit(); it is thrown when get() is called
                TransactionResult res = failingFuture.get();
                System.out.println("Result: " + res);
            } catch (ExecutionException e) {
                // e.getCause() unwraps the actual exception thrown inside call()
                System.out.println("Task failed with cause: " + e.getCause().getMessage());
            }

        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
            System.err.println("Execution interrupted or failed: " + e.getMessage());
        } finally {
            // Always shut down ExecutorService so JVM can exit
            executor.shutdown();
        }
    }
}