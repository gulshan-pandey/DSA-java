package DSA.javaconcepts;


/*
NOTES & INTUITION (Garbage collection + finalize() demo):
- Each `obj = new test()` makes the previous object unreachable (no reference
  left) -> it becomes ELIGIBLE for garbage collection.
- finalize() is called by the GC (on a finalizer thread) just before reclaiming the
  object, so the message prints only for objects the GC actually collects.
- No guarantee it ever runs: GC timing is up to the JVM, and the program may exit
  first. System.gc() is only a request/hint, not a command.
- Object.finalize() is deprecated since Java 9 (marked for removal later);
  use try-with-resources / Cleaner for cleanup instead.
*/
public class test{

    @Override
    protected void finalize() throws Throwable { // not that ...this finalize method runs automatically by the system whenever it need to garbge collection,also it can be done forcefully by calling System.gc() {depricated method in java 9}
      System.out.println("the memory was cleared by Garbage collection!");
    }

public static void main(String[] args) {
  
    test obj;
    for (int i = 0; i < 1000000; i++) {
      obj = new test(); // assigning new objects so that older refrences get destroyed

    }

}



}