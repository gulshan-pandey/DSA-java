
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReadWriteLock;

/*
    ===== KEY POINTS (must know) =====
    1. Lock vs synchronized:
       - synchronized -> implicit, auto-released (even on exception), no timeout, no fairness, can't interrupt waiting.
       - Lock         -> explicit lock()/unlock(), supports tryLock(), timeout, lockInterruptibly(), fairness, multiple Conditions.
    2. ALWAYS unlock() in finally -> otherwise an exception leaves the lock held forever (other threads stuck).
    3. Call lock() BEFORE try, not inside it -> if lock() fails, finally would unlock() a lock you never held
       (IllegalMonitorStateException).
    4. lock()              -> waits forever, cannot be interrupted.
       lockInterruptibly() -> waits, but can be interrupted.
       tryLock()           -> no waiting, returns true/false immediately.
       tryLock(time, unit) -> waits up to the timeout -> helps AVOID DEADLOCK.
    5. Reentrant = same thread can lock again; it keeps a HOLD COUNT. Must unlock() as many times as lock().
       (synchronized is also reentrant.)
    6. Fairness: new ReentrantLock(true) -> longest waiting thread gets the lock first (no starvation),
       but lower throughput. Default is unfair (faster).
    7. ReadWriteLock: many readers together OR one writer alone. Good when reads >> writes.
       A thread can downgrade write -> read, but CANNOT upgrade read -> write (it deadlocks).
    8. Semaphore: limits HOW MANY threads use a resource at once (permits). Not owned by a thread,
       so any thread can release(). Semaphore(1) behaves like a mutex.
    9. Deadlock happens when threads wait on each other's locks. Avoid it by always taking locks in the SAME ORDER,
       using tryLock with a timeout, and keeping locked sections short.
   10. On InterruptedException, restore the flag with Thread.currentThread().interrupt() instead of swallowing it.
*/
public class locks {

    public static void main(String[] args) {


        // BankAccount sbi = new BankAccount();
        // Runnable task = () -> sbi.withdraw(500);

        // Thread t1 = new Thread(task, "Thread-1");
        // Thread t2 = new Thread(task, "Thread-2");
        // t1.start();
        // t2.start();

        ReentrantExample example = new ReentrantExample();
        example.outerMethod();
    }
}

class BankAccount {

    int balance = 1000;

    Lock lock = new ReentrantLock();

    public void withdraw(int amount) {

        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {// try to acquire the lock for 1 second, returns true if  lock is acquired, false otherwise
                                                          
                System.out.println(Thread.currentThread().getName() + ": attempting to lock and withdraw " + amount);
                try {
                    if (balance >= amount) {
                        System.out.println(Thread.currentThread().getName() + ": withdrawal of " + amount + " is successful");
                        balance -= amount;
                        Thread.sleep(3000); // simulate some processing time (> 1s timeout, so the 2nd thread's tryLock fails)
                        System.out.println(Thread.currentThread().getName() + ": completed transaction: remaining balance is " + balance);
                    } else {
                        System.out.println(Thread.currentThread().getName() + ": insufficient balance");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    lock.unlock(); // unlock the lock in finally block to avoid deadlock
                                   // NOTE: unlock only inside the "if (tryLock)" branch -> we only unlock what we acquired
                }

            } else {
                System.out.println(Thread.currentThread().getName() + ": could not acquire lock, try again later");
            }
        } catch (InterruptedException e) { // tryLock(time, unit) throws this if interrupted while waiting
        //    Thread.currentThread().interrupt();
            // System.out.println(Thread.currentThread().getName() + ": was interrupted while waiting for the lock");
            e.printStackTrace();
        }
    }

}




    // there is also a method called lock.tryLock() which will try to acquire the lock and return true if it is successful, otherwise it will return false. 
    // lock.lock() will block the thread until the lock is acquired, it is same as the synchronized block.




// why reentrent lock is reentrant? because it allows the same thread to acquire the lock multiple times without deadlocking.
// you can think it as entering a house, you can enter multiple rooms in the house without getting locked out, but if you try to enter a room that is already locked, you will be locked out. 
 class ReentrantExample {

    private final Lock lock = new ReentrantLock();

    public void outerMethod() {
        lock.lock();
        try {
            System.out.println("Outer method");
            innerMethod();
        } finally {
            lock.unlock();
        }
    }

    public void innerMethod() {
        lock.lock();                // since the lock is Reeantrant, lock is reentrant, so the same thread can acquire the lock multiple times without deadlocking bcz same thread holds it
        try {
            System.out.println("Inner method");
        } finally {
            lock.unlock();          // hold count 2 -> 1; lock is fully released only when it reaches 0 (in outerMethod)
        }
    }
}




// READ WRITE LOCKS--- Allows multiple threads to read resources concurrently, as long as no thread is writing to it And it also ensures exclusive access of write operations.

// Read lock  -> SHARED    (many readers at the same time, blocked only while a writer holds the lock)
// Write lock -> EXCLUSIVE (only one writer, and no readers at the same time)
// Why lock reads at all? Without it a reader may see a stale/half-updated value (visibility + atomicity).
class ReadWriteCounter{
    private  final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final  Lock readLock = lock.readLock();

    private final Lock writeLock = lock.writeLock();

    int count =0;

    private void increment(){
        writeLock.lock();
        try {
            count++;
        } finally {
            writeLock.unlock();
        }
    }

    private int getCount(){
        readLock.lock();
        try{
            return count;

        }finally{
            readLock.unlock();
        }
    }



    public static void main(String[] args) {
        
        ReadWriteCounter counter = new ReadWriteCounter();

        Runnable readTask = () ->{
            for(int i=0; i<10; i++){
                System.out.println(Thread.currentThread().getName() + "  Read Count: " + counter.getCount());
                // try{
                //     Thread.sleep(100);
                // }catch(InterruptedException e){
                //     Thread.currentThread().interrupt();
                //     return;
                // }
            }
        };

        Runnable writeTask = () ->{
            for(int i=0; i<10; i++){
                counter.increment();
                System.out.println(Thread.currentThread().getName() +  " Incremented Count");
                // try{
                //     Thread.sleep(100);
                // }catch(InterruptedException e){
                //     Thread.currentThread().interrupt();
                //     return;
                // }
            }
        };

        Thread readThread1 = new Thread(readTask, "Read-Thread-1");
        Thread readThread2 = new Thread(readTask, "Read-Thread-2");
        Thread writeThread = new Thread(writeTask, "Write-Thread");

        readThread1.start();
        readThread2.start();
        writeThread.start();




        // Semaphore Lock
        /*

        A Semaphore controls how many threads can access a resource simultaneously.
        For example, imagine your application has only 3 database connections available for a particular operation.
        You have 10 threads trying to access that resource.
        A Semaphore with 3 permits ensures that at most 3 threads access it simultaneously.
        
        */

        SharedResource resource = new SharedResource();

        for (int i = 1; i <= 10; i++) {

        new Thread(resource::accessResource, "Thread-" + i).start();


        }
    }

}





// Semaphor lock

class SharedResource {

    private final Semaphore semaphore = new Semaphore(3); // 3 permits -> max 3 threads inside at once
    // acquire() -> take a permit (blocks if none left);  release() -> give it back
    // tryAcquire() / tryAcquire(timeout, unit) -> non-blocking / timed versions
    // new Semaphore(3, true) -> fair, permits go to threads in the order they waited

    public void accessResource() {

        try {
            semaphore.acquire();

            System.out.println(
                    Thread.currentThread().getName()
                    + " accessing resource"
            );

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            semaphore.release();
            // CAUTION: if acquire() is interrupted, this still runs and releases a permit we never got
            //          -> permits grow above 3. Safer: call acquire() BEFORE try, then try { ... } finally { release(); }
        }
    }
}

