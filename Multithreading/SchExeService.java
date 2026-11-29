import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/*
    ===== KEY POINTS (must know) =====
    1. ScheduledExecutorService -> runs tasks after a DELAY or PERIODICALLY. Modern replacement for java.util.Timer
       (Timer uses 1 thread and dies on any exception; the scheduler uses a pool and survives).
    2. schedule(task, delay, unit)                            -> runs ONCE after the delay.
       scheduleAtFixedRate(task, initialDelay, period, unit)    -> START times are fixed (0, 3, 6...).
       scheduleWithFixedDelay(task, initialDelay, delay, unit)  -> waits 'delay' AFTER the previous run ENDS.
    3. Periodic runs of the SAME task never overlap. If a run takes longer than the period, the next run starts late
       (right after it ends), never in parallel.
    4. !! If a periodic task throws an exception, all its future runs are SILENTLY cancelled.
       -> wrap the body in try/catch.
    5. Every schedule method returns a ScheduledFuture -> cancel(false) lets a running execution finish,
       cancel(true) interrupts it. getDelay() shows the time left.
    6. Pool threads are NON-daemon -> JVM keeps running until you call shutdown().
    7. After shutdown():
       - periodic tasks are cancelled (by default)
       - already scheduled one-shot delayed tasks STILL run (by default)
       - new submissions are rejected (RejectedExecutionException)
    8. shutdown()     -> graceful, no new tasks, finishes existing ones.
       shutdownNow()  -> interrupts running tasks, returns the ones still waiting.
       awaitTermination(timeout, unit) -> waits until the pool finishes after shutdown.
    9. Pool size = how many scheduled tasks can run AT THE SAME TIME. With 1 thread, a slow task delays all others.
*/
public class SchExeService {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1); // 1 thread -> all tasks below share it

        scheduler.schedule(() -> System.out.println("scheduling the task "),
                             3,
                            TimeUnit.SECONDS);

        // scheduler.shutdown();
                   



        // Schedule a task to run at a fixed rate of every 3 seconds                    
        ScheduledFuture<?> fixedRate = scheduler.scheduleAtFixedRate(() -> {
            System.out.println(" Scheduling task at every 3 second of delay");
        }, 1, 3, TimeUnit.SECONDS);


        // we need to do it because the scheduler will keep running until we shutdown it manually and also the simple scheduler.shutdown() will immediately end the program

        scheduler.schedule(() ->{
            System.out.println("initiating shutdown after 7seconds ");
            scheduler.shutdown(); // NOTE: this stops the periodic tasks at 7s, but the 10s one-shot task below still runs
        }
        , 7, TimeUnit.SECONDS);             



        // Schedule a task to run with a fixed delay of 2 seconds after the previous task completes

        ScheduledFuture<?> fixedDelay = scheduler.scheduleWithFixedDelay(()-> System.out.println("scheduleing task at fixed delay of 2 sec after every execution"), 5, 2, TimeUnit.SECONDS);


           scheduler.schedule(() -> {

            // cancel(false) -> don't interrupt if currently running, just stop future runs
            fixedRate.cancel(false);
            fixedDelay.cancel(false);

            scheduler.shutdown();

        }, 10, TimeUnit.SECONDS);



            
    /*

    Fixed-rate example

    Task duration = 5 seconds · Period = 2 seconds
    1. 0 seconds
    
    Task 1 starts.
    2. 5 seconds
    
    Task 1 finishes. Task 2 starts immediately because its scheduled start time has already passed.
    3. 10 seconds
    
    Task 2 finishes. Task 3 starts immediately.


    


    Fixed-delay example

    Task duration = 5 seconds · Delay = 2 seconds
    1. 0 seconds
    
    Task 1 starts.
    2. 5 seconds
    
    Task 1 finishes.
    3. 7 seconds
    
    Task 2 starts — 2 seconds after Task 1 finished.
    4. 12 seconds
    
    Task 2 finishes.
    5. 14 seconds
    
    Task 3 starts.

    */







    // NewCahcedThreadPool -- newCachedThreadPool() is a factory method of the Executors class that creates an ExecutorService with dynamically created and reusable worker threads.
    
    /*
    Core pool size = 0
    Maximum pool size = Integer.MAX_VALUE
    Keep-alive time = 60 seconds
    Work queue = SynchronousQueue
    Idle threads are reused.

    Good for : many SHORT-lived async tasks.
    Danger   : no upper limit on threads -> a burst of slow tasks can create thousands of threads (OutOfMemoryError).
               For production, prefer a bounded ThreadPoolExecutor.
    SynchronousQueue holds NO tasks -> each task is handed directly to an idle thread, or a new thread is created.

    Other factories, for comparison:
    newFixedThreadPool(n)     -> n threads, UNBOUNDED queue (tasks can pile up -> memory risk)
    newSingleThreadExecutor() -> 1 thread, tasks run one by one in order
    newWorkStealingPool()     -> ForkJoinPool, for CPU-bound divide & conquer work
    */
    ExecutorService executor = Executors.newCachedThreadPool();

    for (int i = 1; i <= 3; i++) {

        int taskId = i;

        executor.submit(() -> {

            System.out.println(
                "Task " + taskId +
                " executed by " + Thread.currentThread().getName()
            );

        });
    }

    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }

    // After 1 sec the earlier threads are idle (< 60s keep-alive) -> this task REUSES one of them, no new thread
    executor.submit(() -> {

        System.out.println(
            "New task executed by " + Thread.currentThread().getName()
        );

    });

    executor.shutdown();


    }
}





