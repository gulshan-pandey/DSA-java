package DSA.queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class NumberOfRecentCalls {
    

    /**
     * 
     * You have a RecentCounter class which counts the number of recent requests within a certain time frame.

    Implement the RecentCounter class:

    RecentCounter() Initializes the counter with zero recent requests.
    int ping(int t) Adds a new request at time t, where t represents some time in milliseconds, and returns the number of requests that has happened in the past 3000 milliseconds (including the new request). Specifically, return the number of requests that have happened in the inclusive range [t - 3000, t].
    It is guaranteed that every call to ping uses a strictly larger value of t than the previous call.

    

    Example 1:

    Input
    ["RecentCounter", "ping", "ping", "ping", "ping"]
    [[], [1], [100], [3001], [3002]]
    Output
    [null, 1, 2, 3, 3]

    Explanation
    RecentCounter recentCounter = new RecentCounter();
    recentCounter.ping(1);     // requests = [1], range is [-2999,1], return 1
    recentCounter.ping(100);   // requests = [1, 100], range is [-2900,100], return 2
    recentCounter.ping(3001);  // requests = [1, 100, 3001], range is [1,3001], return 3
    recentCounter.ping(3002);  // requests = [1, 100, 3001, 3002], range is [2,3002], return 3
     */
}


/*
NOTES & INTUITION (sliding time window with a queue):
- Keep only the pings inside [t-3000, t]. Since t is strictly increasing, the oldest
  ping is always at the head -> pop from the head while head < t-3000.
- Answer = queue size after cleanup (includes the new ping).
- Uses PriorityQueue (min-heap): works since head = smallest = oldest, but add is
  O(log n). A plain FIFO LinkedList/ArrayDeque is enough and O(1) (see below).
- q.remove(q.peek()) removes by object; q.poll() is the simpler/cheaper equivalent.
- Time: amortized O(1) per ping for FIFO (O(log n) with PQ), Space: O(3000) max window.
*/
class RecentCounter {
 Queue<Integer> q ;
    public RecentCounter() {
        q = new PriorityQueue<>();

    }
    
    public int ping(int t) {
        q.add(t);
        while(q.peek()<t-3000){
            q.remove(q.peek());
        }
        return q.size();

    }
}

// Alternatively


/*
NOTES & INTUITION (plain FIFO queue - the standard solution):
- Pings arrive in increasing order, so a normal queue is already sorted.
- add t, then poll() all pings older than t-3000; size() is the answer.
- Each ping is added once and polled at most once -> amortized O(1).
- Note: would need `import java.util.LinkedList;` if uncommented.
- Space: O(W), W = pings within any 3000 ms window.
*/
// class RecentCounter {
//     private Queue<Integer> queue;

//     public RecentCounter() {
//         queue = new LinkedList<>();
//     }
    
//     public int ping(int t) {
//         queue.add(t);
//         while (queue.peek() < t - 3000) {
//             queue.poll();
//         }
//         return queue.size();
//     }
// }
