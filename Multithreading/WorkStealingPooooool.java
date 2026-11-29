import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RecursiveTask;

/*
    It creates a fork join pool executor. And in a fork join pool executor a Big task can be divided into sub tasks using fork() And after that, we call join() Where it will wait for each subtask to finish. Then it return the final result
    Each thread will have each dequeue for it, named work stealing queue.
    Each thread have the priority to execute the task in its work stealing Then, if empty, then refers to the others work stealing queue
    Used for cpu Intensive tasks It also has one more queue name Submission queue.
    Submission queue: Threads will pick tasks in their own work stealing pool -> Then in the submission queue -> Then in other threads queue And then work steal happens
    Task can be split into multiple subtasks For that task should extend :   1) Recursive Task  2) Recursive Action

*/

/*
    ===== KEY POINTS (must know) =====
    1. RecursiveTask<V>  -> compute() RETURNS a result (e.g. sum, count).
       RecursiveAction   -> compute() returns NOTHING (e.g. sort an array in place).
    2. Executors.newWorkStealingPool() internally returns a ForkJoinPool
       (parallelism = number of CPU cores by default).
    3. Own deque: a thread pushes/pops its OWN tasks from the HEAD (LIFO, cache friendly).
       Stealing: idle threads steal from the TAIL of others' deques (FIFO, bigger chunks, less contention).
    4. Threshold matters: too small -> too many tiny tasks (overhead > benefit),
       too big -> not enough parallelism. Tune it (here 4 for sum, 10_000 for primes).
    5. Best pattern: left.fork(); right.compute(); left.join();
       -> current thread does useful work instead of just waiting.
       If you fork multiple tasks, join() them in reverse order of fork().
    6. invoke(task)  -> blocks & returns result directly.
       submit(task)  -> returns Future, call get() later.
       execute(task) -> fire and forget, no result.
    7. ForkJoinPool.commonPool() is shared JVM-wide (also used by parallel streams & CompletableFuture),
       never shutdown() it. A pool created with new ForkJoinPool() SHOULD be shutdown().
    8. Good for CPU-bound, divide & conquer work. AVOID blocking I/O inside compute()
       -> it blocks worker threads and starves the pool.
    9. Worker threads are DAEMON threads -> JVM won't wait for them; main must wait for the result (join/invoke/get).
   10. Benchmarking: warm up the JVM (JIT) first and use System.nanoTime() for elapsed time.
*/
public class WorkStealingPooooool {

    public static void main(String[] args) {

        // ==================== 1. Sum computation (ComputeSumTask) ====================

        // long starttime = System.currentTimeMillis();
        // ForkJoinPool pool = ForkJoinPool.commonPool();
        // Future<Integer> futureObj = pool.submit(new ComputeSumTask(0,100));

        // try {
        //     System.out.println(futureObj.get());
        //     System.out.println("time taken : - " + (System.currentTimeMillis() - starttime));
        // } catch (Exception e) {

        // }

        //    long startTime = System.currentTimeMillis();

        // int totalSum = computeSum(0, 100);

        // System.out.println(totalSum);
        // System.out.println("Time taken: " + (System.currentTimeMillis() - startTime));


        // ==================== 2. Prime number count (PrimeNumberComparison) ====================

        PrimeNumberComparison.run();
    }

    private static int computeSum(int start, int end) {
        int totalSum = 0;
        for (int i = start; i <= end; i++) {
            totalSum += i;
        }
        return totalSum;
    }
}


// ============================================================================
// 1. Sum computation using ForkJoin
// ============================================================================
class ComputeSumTask extends RecursiveTask<Integer> {

    int start;
    int end;

    ComputeSumTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        // System.out.println("--------------------------" + Thread.currentThread().getName());
        if (end - start <= 4) {
            int totalSum = 0;
            for (int i = start; i <= end; i++) {
                totalSum += i;
            }
            return totalSum;
        } else {
            //split the task
            int mid = (start + end) / 2;
            ComputeSumTask leftTask = new ComputeSumTask(start, mid);
            ComputeSumTask rightTask = new ComputeSumTask(mid + 1, end);

            // fork the subtasks for the parallel execution
            // NOTE: forking BOTH works, but the current thread just sits idle waiting.
            //       Better: leftTask.fork(); int rightResult = rightTask.compute(); (see PrimeTask)
            leftTask.fork();
            rightTask.fork();

            //combine the result of the subtasks
            int leftResult = leftTask.join();
            int rightResult = rightTask.join();

            return leftResult + rightResult;
        }
    }
}


// ============================================================================
// 2. Prime number count: sequential vs ForkJoin
// ============================================================================
class PrimeNumberComparison {

    static final int LIMIT = 5_000_000;

    // Traditional sequential execution
    static long sequentialCount(int start, int end) {
        long count = 0;
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                count++;
            }
        }
        return count;
    }

    // Check whether a number is prime
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // ForkJoin implementation
    static class PrimeTask extends RecursiveTask<Long> {

        int start, end;

        PrimeTask(int start, int end) {
            this.start = start;
            this.end = end;
        }

        @Override
        protected Long compute() {
            // Base condition
            if (end - start <= 10_000) {
                long count = 0;
                for (int i = start; i < end; i++) {
                    if (isPrime(i)) {
                        count++;
                    }
                }
                return count;
            }

            // Divide task
            int mid = (start + end) / 2;
            PrimeTask left = new PrimeTask(start, mid);
            PrimeTask right = new PrimeTask(mid, end);

            // Fork and compute
            left.fork();                        // push left half to this thread's deque (can be stolen)
            long rightResult = right.compute(); // do right half ourselves, no extra task overhead
            long leftResult = left.join();      // wait for left (or run it ourselves if not stolen yet)

            return leftResult + rightResult;
        }
    }

    static void run() {
        ForkJoinPool pool = new ForkJoinPool();

        // Warm-up JVM
        sequentialCount(2, 100_000);
        pool.invoke(new PrimeTask(2, 100_001));

        // 1. Sequential execution
        long start1 = System.nanoTime();
        long sequentialResult = sequentialCount(2, LIMIT);
        long end1 = System.nanoTime();

        // 2. Parallel execution
        long start2 = System.nanoTime();
        long parallelResult = pool.invoke(new PrimeTask(2, LIMIT + 1));
        long end2 = System.nanoTime();

        System.out.println("Sequential Result: " + sequentialResult);
        System.out.println("Parallel Result: " + parallelResult);
        System.out.println("Sequential Time: " + (end1 - start1) / 1_000_000.0 + " ms");
        System.out.println("Parallel Time: " + (end2 - start2) / 1_000_000.0 + " ms");

        pool.shutdown(); // own pool -> shut it down (never do this for commonPool)
    }
}
