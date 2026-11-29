
import java.util.concurrent.*;

/*
    ===== KEY POINTS (must know) =====
    1. Virtual thread = lightweight thread managed by the JVM, not the OS (Java 21+, Project Loom).
       Platform thread = classic thread, 1:1 with an OS thread (~1MB stack, expensive, limited to a few thousand).
    2. Many virtual threads run on a FEW "carrier" (platform) threads, a ForkJoinPool with ~1 thread per CPU core.
       When a virtual thread BLOCKS (sleep, I/O, lock wait), it UNMOUNTS from its carrier,
       so the carrier is free to run another virtual thread.
    3. Best for I/O-bound, blocking work (HTTP calls, DB queries, files) -> millions of concurrent tasks.
       NOT faster for CPU-bound work (there are still only as many cores) -> use ForkJoin / parallel streams for that.
    4. They are cheap -> DON'T POOL them. Create one per task (newVirtualThreadPerTaskExecutor).
    5. Ways to create one:
       Thread.ofVirtual().start(runnable)
       Thread.startVirtualThread(runnable)
       Executors.newVirtualThreadPerTaskExecutor()
    6. Pinning: the virtual thread can't unmount and blocks its carrier thread.
       - inside synchronized blocks (JDK 21-23; fixed in JDK 24) -> prefer ReentrantLock there
       - during native calls
    7. Virtual threads are always DAEMON threads, with NORM priority (setPriority / setDaemon have no effect).
    8. Avoid big ThreadLocal caches -> with millions of threads that costs a lot of memory.
    9. Limit access to scarce resources (e.g. DB connections) with a Semaphore, not with pool size.
   10. Since Java 19, ExecutorService is AutoCloseable -> try-with-resources calls close(),
       which WAITS for all submitted tasks to finish (that's why "All tasks completed" prints last).
*/
public class VirtualThreadDemo {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        try (ExecutorService executor =
                Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 1; i <= 1000; i++) {

                int taskNumber = i;

                executor.submit(() -> {

                    System.out.println(
                        "Task " + taskNumber +
                        " | " + Thread.currentThread() // prints like VirtualThread[#22]/runnable@ForkJoinPool-1-worker-3 (the worker is the carrier)
                    );

                    try {
                        // Simulating a blocking operation
                        // virtual thread unmounts here -> carrier runs other tasks meanwhile
                        // => 1000 tasks x 1 sec finish in ~1 sec total, not 1000 sec
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                });
            }

        } // executor.close() is called here automatically -> waits for all 1000 tasks

        System.out.println("All tasks completed");

        System.out.println(
            "Time taken: " +
            (System.currentTimeMillis() - start) + " ms"
        );
    }
}
