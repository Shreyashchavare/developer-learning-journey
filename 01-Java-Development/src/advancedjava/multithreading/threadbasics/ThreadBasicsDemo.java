package advancedjava.multithreading.threadbasics;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Exercise 1: Extending Thread
class CustomThread extends Thread {
    public CustomThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("[Ex 1] Running inside: " + Thread.currentThread().getName());
    }
}

// Exercise 2: Implementing Runnable
class CustomRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("[Ex 2] Runnable task on: " + Thread.currentThread().getName());
    }
}

// Exercise 3: Implementing Callable<V>
class DataFetchCallable implements Callable<String> {
    private final String resourceName;

    public DataFetchCallable(String resourceName) {
        this.resourceName = resourceName;
    }

    @Override
    public String call() throws Exception {
        Thread.sleep(300); // Simulate I/O latency
        return "Fetched payload for [" + resourceName + "] by " + Thread.currentThread().getName();
    }
}

public class ThreadBasicsDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("=== Exercise 1 & 2: Thread & Runnable ===");
        Thread t1 = new CustomThread("Worker-Thread-1");
        Thread t2 = new Thread(new CustomRunnable(), "Worker-Runnable-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\n=== Exercise 3: Callable & Future ===");
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> futureResult = executor.submit(new DataFetchCallable("UserProfile"));
        // future.get() blocks until the Callable finishes and returns the value
        System.out.println("[Ex 3] Result: " + futureResult.get());
        executor.shutdown();

        System.out.println("\n=== Exercise 4: Three Threads Running Simultaneously ===");
        Runnable concurrentTask = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("[Ex 4] " + Thread.currentThread().getName() + " -> step " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        Thread c1 = new Thread(concurrentTask, "Alpha");
        Thread c2 = new Thread(concurrentTask, "Beta");
        Thread c3 = new Thread(concurrentTask, "Gamma");
        c1.start();
        c2.start();
        c3.start();
        c1.join();
        c2.join();
        c3.join();

        System.out.println("\n=== Exercise 5: start() vs run() ===");
        Thread demoThread = new Thread(() ->
                System.out.println("[Ex 5] Executed on thread: " + Thread.currentThread().getName()),
                "Spawned-Thread"
        );
        demoThread.run();   // Runs synchronously on 'main'
        demoThread.start(); // Spawns 'Spawned-Thread'
        demoThread.join();

        System.out.println("\n=== Exercise 6: Coordinating with join() ===");
        Thread dbInit = new Thread(() -> {
            try {
                System.out.println("[Ex 6] Initializing database connection...");
                Thread.sleep(400);
                System.out.println("[Ex 6] Database ready!");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        dbInit.start();
        dbInit.join(); // Main thread waits here until dbInit terminates
        System.out.println("[Ex 6] Starting web server after DB initialization.");

        System.out.println("\n=== Exercise 7: Interrupting a Thread Properly ===");
        Thread longTask = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    System.out.println("[Ex 7] Processing batch...");
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("[Ex 7] Interrupted during sleep! Cleaning up and exiting...");
                    Thread.currentThread().interrupt(); // Restore interrupt status
                    break;
                }
            }
        }, "Batch-Processor");

        longTask.start();
        Thread.sleep(800);
        longTask.interrupt(); // Signal the thread to stop
        longTask.join();

        System.out.println("\n=== Bonus: Daemon Thread ===");
        Thread monitorDaemon = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(200);
                    System.out.println("[Daemon] Heartbeat check...");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        monitorDaemon.setDaemon(true);
        monitorDaemon.start();
        Thread.sleep(300);
        System.out.println("Main thread exiting -> JVM will automatically terminate daemon thread.");
    }
}
