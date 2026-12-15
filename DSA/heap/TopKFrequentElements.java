package DSA.heap;
public class TopKFrequentElements {
    /*
     * Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

 

        Example 1:

        Input: nums = [1,1,1,2,2,3], k = 2
        Output: [1,2]
        Example 2:

        Input: nums = [1], k = 1
        Output: [1]
        
     * 
     * 
     */
}



/*
NOTES & INTUITION (Frequency map + pick max k times):
- Count frequencies in a HashMap, then k times: scan the map for the key with the
  highest count, store it, and remove it so the next scan finds the next highest.
- Output is correct; it's just slower than the follow-up asks.
  Real cost is O(n + k*u) where u = number of distinct values (O(n*k) worst case).
- Space: O(u) for the map.
*/
// class Solution {                                          // O(nlongn)------> but required time is O(n) hence wrong answer
//     public int[] topKFrequent(int[] nums, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         int[] arr = new int[k];
//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }
//         for (int j = 0; j < k; j++) {
//             int max = Integer.MIN_VALUE;
//             int maxvalue = Integer.MIN_VALUE;
//             for (var entry : map.entrySet()) {
//                 if (entry.getValue() > max) {
//                     max = entry.getValue();
//                     maxvalue = entry.getKey();
//                 }
//             }
//             arr[j] = maxvalue;
//             map.remove(maxvalue);

//         }
//         return arr;
//     }
// }




/*
NOTES & INTUITION (Max-heap of map entries):
- Count frequencies, push all Map.Entry objects into a PriorityQueue ordered by
  value descending ((a,b) -> b.getValue() - a.getValue()) = max-heap.
- poll() k times -> the k most frequent keys.
- Time: O(n + u log u) (u distinct values), Space: O(u).
*/
// class Solution {                                             //priority queue approach O(nlongn)------> but required time is O(n) hence wrong answer
//     public int[] topKFrequent(int[] nums, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         int[] arr = new int[k];
//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         PriorityQueue<Map.Entry<Integer, Integer>>q = new PriorityQueue<>((a,b) -> b.getValue() -a.getValue());

//         q.addAll(map.entrySet());

//         for(int i=0; i<k; i++){
//             arr[i]= q.poll().getKey();
//         }
//         return arr;
//     }
// }


//OR-------------------------------------------------------------------


/*
NOTES & INTUITION (Max-heap of keys, comparator reads the map):
- Same as above but the heap stores just the keys; the comparator
  (a, b) -> map.get(b) - map.get(a) orders keys by their frequency (max first).
- Keys' frequencies must not change after insertion (they don't here).
- Time: O(n + u log u), Space: O(u).
*/
// class Solution {                                             // O(nlogn)
//     public int[] topKFrequent(int[] nums, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         int[] arr = new int[k];
//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         // PriorityQueue to sort keys based on their frequencies
//         PriorityQueue<Integer> q = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));

//         // Add all keys into the PriorityQueue
//         for (int key : map.keySet()) {
//             q.add(key);
//         }

//         for (int i = 0; i < k; i++) {
//             arr[i] = q.poll();
//         }
        
//         return arr;
//     }
// }








/*
NOTES & INTUITION (Min-heap of size k):
- Keep only the k most frequent seen so far: min-heap by frequency; when the size
  exceeds k, poll() removes the LEAST frequent -> survivors are the top k.
- Heap never grows beyond k+1 -> each op is O(log k) instead of O(log u).
- `while(k-- > 0) arr[k] = poll()` fills from the back (any order is accepted anyway).
- Leftover System.out.println(minheap) is just debug output.
- Time: O(n + u log k), Space: O(u + k).
*/
// class Solution {                                                   // O(nlogk) ----> slightly better approach
//     public int[] topKFrequent(int[] nums, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         int[] arr = new int[k];
//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         // PriorityQueue to sort keys based on their frequencies... in java priority queue is the implementation of heap-----> and have log n time complexity
//         PriorityQueue<Integer> minheap = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));

//         // Add all keys into the PriorityQueue
//         for (int key : map.keySet()) {
//             minheap.add(key);
//             if(minheap.size()>k){
//                 minheap.poll();
//             }
//         }
//          System.out.println(minheap);

//        while(k-- >0){
//         arr[k]=minheap.poll();
//        }
        
//         return arr;
//     }
// }






/*
NOTES & INTUITION (Bucket sort by frequency - O(n)):
- A frequency is between 1 and n, so make n+1 buckets: arr[freq] = list of numbers
  that appear exactly freq times.
- Walk buckets from highest freq down, collecting numbers until k are taken.
- No sorting/heap needed -> linear time. `new ArrayList[...]` gives an unchecked
  generic-array warning (harmless).
- Time: O(n), Space: O(n).
*/
// class Solution {            //bucket sort  O(n) approach  MOST OPTIMAL SOLUTION
//    public int[] topKFrequent(int[] nums, int k){
       
//        Map<Integer,Integer> map = new HashMap<>();

//        for(int elem : nums){
//            map.put(elem,map.getOrDefault(elem,0)+1);
//        }

//        List<Integer> [] arr = new ArrayList[nums.length+1];

//        for(int key : map.keySet()){
//            int freq = map.get(key);
//            if(arr[freq]==null){
//                arr[freq] = new ArrayList<>();
//            }
//            arr[freq].add(key);
//        }

//        int [] ans = new int[k];
//        int index=0;
       

//     for(int i= arr.length-1; i>=0 && index< k; i--){
//            if(arr[i]!=null){
//                for(int j =0; j< arr[i].size()&& index<k; j++){
//                    ans[index++] = arr[i].get(j);
//                }
//            }
//        }
   
   
//    return ans;
//    }
// }
