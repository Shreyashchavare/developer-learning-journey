package advancedjava.multithreading.basics.thread;

//1. Creating thread by extending Thread class
class WorkerThread extends Thread {
    private final int taskDurationMs;
    public WorkerThread(String name, int taskDurationMs) {
        super(name);
        this.taskDurationMs = taskDurationMs;
    }
    @Override
    public void run() {
        System.out.println("[" +getName() +"] Running on thread: " + Thread.currentThread().getName());
        try {
            // Demonstrates sleep() -> puts thread into TIMED_WAITING
            Thread.sleep(taskDurationMs);
            System.out.println("[" + getName() + "] Completed work after " + taskDurationMs + "ms.");
        } catch (InterruptedException e) {
            // Restore interrupted status and exit gracefully
            Thread.currentThread().interrupt();
            System.out.println("[" + getName() + "] Was interrupted during sleep! Exiting cleanly.");
        }
    }
}

class ThreadBasicsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Thread Lifecycle & States ===");
        demonstrateLifecycle();

        System.out.println("\n=== 2. start() vs run() ===");
        demonstrateStartVsRun();

        System.out.println("\n=== 3. sleep(), join(), and interrupt() ===");
        demonstrateSleepJoinInterrupt();

        System.out.println("\n=== 4. Daemon Threads & Priorities ===");
        demonstrateDaemonAndPriority();

        System.out.println("\n=== 5. Sequential vs Concurrent Execution ===");
        compareSequentialVsConcurrent();
    }

    private static void demonstrateLifecycle() throws InterruptedException {
        Thread lifeCycleThread = new Thread(()->{
            try {
                Thread.sleep(300);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }, "LifeCycle-Worker");

        System.out.println("State after creation: " + lifeCycleThread.getState()); // NEW
        lifeCycleThread.start();
        System.out.println("State right after start(): " + lifeCycleThread.getState()); //RUNNABLE

        Thread.sleep(100); //Give worker time to enter sleep
        System.out.println("State while sleeping : " + lifeCycleThread.getState()); // TIMED_WAITING

        lifeCycleThread.join(); // Main thread wait until worker finishes
        System.out.println("State after completion: " + lifeCycleThread.getState()); // TERMINATED

    }

    private static void demonstrateStartVsRun() {
        WorkerThread t1 = new WorkerThread("DirectRunTask", 100);
        WorkerThread t2 = new WorkerThread("AsyncStartTask", 100);

        // Executes on 'main' thread synchronously (No new thread created)
        t1.run();

        // Spawns a brand new OS thread and runs asynchronously
        t2.start();
        try {
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void demonstrateSleepJoinInterrupt() throws InterruptedException {
        WorkerThread fastWorker = new WorkerThread("Fast-Worker", 400);
        WorkerThread stuckWorker = new WorkerThread("Long-Worker", 5000);

        fastWorker.start();
        stuckWorker.start();

        // Main thread waits for fastWorker to finish using join()
        fastWorker.join();
        System.out.println("[Main] Fast-Worker joined. Now interrupting Long-Worker...");

        // Interrupt stuckWorker so we don't wait 5 seconds
        stuckWorker.interrupt();
        stuckWorker.join();
    }

    private static void demonstrateDaemonAndPriority(){
        Thread monitorDaemon = new Thread(()->{
            while (true) {
                try {
                    System.out.println("[Daemon-Monitor] Background health check... ");
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }, "Background-Monitor");

        // Must be set BEFORE calling start()
        monitorDaemon.setDaemon(true);
        monitorDaemon.setPriority(Thread.MIN_PRIORITY); // Hint only
        System.out.println("Is Daemon: " + monitorDaemon.isDaemon() + ", Priority: " + monitorDaemon.getPriority());

        monitorDaemon.start();
        // Because no user threads remain after main ends, JVM kills monitorDaemon automatically
    }

    private static void compareSequentialVsConcurrent() throws InterruptedException {
        int taskCount = 3;
        int workTimeMs = 500;

        // Sequential execution (using run() on main thread)
        long seqStart = System.currentTimeMillis();
        for(int i = 0; i < taskCount; i++){
            new WorkerThread("Seq-"+ i, workTimeMs).run();
        }
        long seqDuration = System.currentTimeMillis() - seqStart;

        // Concurrent execution (using start() + join())
        long conStart = System.currentTimeMillis();
        WorkerThread[] workers = new WorkerThread[taskCount];
        for(int i = 0; i < taskCount; i++){
            workers[i] = new WorkerThread("Con-" +( i + 1), workTimeMs);
            workers[i].start();
        }
        for(WorkerThread worker : workers){
            worker.join();
        }

        long conDuration = System.currentTimeMillis() - conStart;

        System.out.println("Sequential Total Time: ~" + seqDuration + "ms (Expected ~1500ms)");
        System.out.println("Concurrent Total Time: ~" + conDuration + "ms (Expected ~500ms)");

    }


}