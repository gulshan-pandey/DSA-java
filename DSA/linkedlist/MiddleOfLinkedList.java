package DSA.linkedlist;

public class MiddleOfLinkedList {
    
}




/*
NOTES & INTUITION (slow/fast pointers - tortoise and hare):
- fast moves 2 steps, slow moves 1; when fast reaches the end, slow is halfway.
- Loop condition fast != null && fast.next != null -> for even length slow ends
  on the SECOND middle (e.g. 1-2-3-4 -> 3).
- Returns slow.data (GFG returns the value, not the node).
- One pass, no counting needed.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     int getMiddle(Node head) {
//         // Your code here.
//         Node slow = head;
//         Node fast = head;
        
//         while(fast!=null && fast.next!= null){
            
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow.data;
//     }
// }




/*
NOTES & INTUITION (count length, then walk n/2 steps):
- First pass counts nodes (num); second pass moves num/2 steps from head.
- num/2 steps lands on the second middle for even length, same as slow/fast.
- Two passes vs one pass for slow/fast, but same big-O.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     int getMiddle(Node head) {
//         Node curr = head;
//         int num=0;
//         while(curr!=null){
//             num++;
//             curr=curr.next;
//         }
        
//         curr=head;
//         for(int i =0; i<num/2; i++){
//             curr =curr.next;
//         }
        
//         return curr.data;
//     }
// }   
