package DSA.hashing;
import java.util.*;

/*
NOTES & INTUITION (hashing with separate chaining - implementation basics):
- Hash table = array (ArrayList) of `bucket` slots, each slot a LinkedList (chain).
- Hash function: index = key % bucket. Keys that collide (e.g. 72, 712, 82, 52 with
  bucket 10 -> index 2) just get appended to the same chain.
- insert: O(1); search/remove: O(1 + chain length) average, O(n) worst case if
  everything collides. Load factor = n / bucket decides average chain length.
- Pick bucket as a prime (not 10) to spread keys better.
- BUG NOTE: remove() calls remove((Integer) i) -> removes the INDEX value, not the key;
  it should be remove((Integer) key). Also negative keys give a negative index.
- Space: O(bucket + n).
*/
public class Myhash {
    int bucket;
    private ArrayList<LinkedList<Integer>> table;
    Myhash(int b){  // declares the size
        bucket =b;
        table = new ArrayList<LinkedList<Integer>>();
        for(int i =0; i<b;i++){
            table.add(new LinkedList<Integer>());
        }
    }

    void insert(int key){

        int i = key%bucket;
        table.get(i).add(key);
    }

    void remove(int key){
        int i = key% bucket;
        table.get(i).remove((Integer) i);
    }

    boolean search(int key){
        int i =key % bucket;
        return table.get(i).contains(key);
    }



    public static void main(String[] args) {

        Myhash hash = new Myhash(10);
        hash.insert(70);
        hash.insert(71);
        hash.insert(56);
        hash.insert(9);
        hash.insert(7);
        hash.insert(74);
        hash.insert(712);
        hash.insert(82);
        hash.insert(47);
        hash.insert(52);
        hash.insert(79);

        System.out.println(hash.search(56));
        System.out.println(hash.table);

    }
}




