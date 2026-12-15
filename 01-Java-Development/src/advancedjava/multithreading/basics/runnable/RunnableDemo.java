package advancedjava.multithreading.basics.runnable;

// Implementing Runnable to define a reusable task
class PrintTask implements Runnable{
    private final String taskName;
    public PrintTask(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 3; i++) {
            System.out.println(taskName + " - Step " + i + " | Worker: " + Thread.currentThread().getName());
            try{
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// Shared task accessing a shared resource across multiple threads
class TicketBookingTask implements Runnable{
    private int availableTickets = 5;

    @Override
    public void run() {
        // Synchronised block prevents race conditions on the shared variable
        synchronized (this){
            if(availableTickets > 0){
                System.out.println(Thread.currentThread().getName() + " booked ticket #" + availableTickets);
                availableTickets--;
            } else {
                System.out.println(Thread.currentThread().getName() + " Failed: sold out !");
            }
        }
    }
}
public class RunnableDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Multiple Distinct Runnable Tasks ===");

        // Passing runnable instances to thread objects
        Runnable emailTask = new PrintTask("Send-Email");
        Runnable reportTask = new PrintTask("Generate-Report");

        Thread t1 = new Thread(emailTask, "Worker-1");
        Thread t2 = new Thread(reportTask, "Worker-2");

        // 4. Lambda implementation of Runnable
        Thread t3 = new Thread(() -> {
            System.out.println("Lambda-Cleanup running on " + Thread.currentThread().getName());
        }, "Worker-3");

        t1.start();
        t2.start();
        t3.start();

        // Wait for first batch to finish before starting shared demo
        t1.join();
        t2.join();
        t3.join();

        System.out.println("\n=== 2. Shared Task & Shared Resource Execution ===");
        // Single Runnable instance shared among 6 threads
        TicketBookingTask sharedBookingTask = new TicketBookingTask();

        for (int i = 1; i <= 6; i++) {
            Thread userThread = new Thread(sharedBookingTask, "User-" + i);
            userThread.start();
        }
    }
}
