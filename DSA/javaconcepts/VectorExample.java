package DSA.javaconcepts;

import java.util.*;

/*
NOTES & INTUITION (Vector basics - file is only a stub, main is empty):
- java.util.Vector = legacy growable array (like ArrayList) but every method is
  synchronized -> thread-safe, yet slower in single-threaded code.
- Grows by doubling capacity by default (ArrayList grows ~1.5x).
- Common ops: add(), get(i), set(i, x), remove(i), size(), firstElement(), lastElement().
- Modern preference: ArrayList, or Collections.synchronizedList / CopyOnWriteArrayList
  when thread-safety is needed. Stack extends Vector.
- get/set: O(1), add at end: amortized O(1), insert/remove in middle: O(n).
*/
public class VectorExample {
  

   public static void main(String args[]) {
      // Create a vector
     

   }
}
