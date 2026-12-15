package DSA.linkedlist;
public class LinkedListCycleII {
    /**
     * 
     * Given the head of a linked list, return the node where the cycle begins. If there is no cycle, return null.

        There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the next pointer. Internally, pos is used to denote the index of the node that tail's next pointer is connected to (0-indexed). It is -1 if there is no cycle. Note that pos is not passed as a parameter.

        Do not modify the linked list.

        

        Example 1:


        Input: head = [3,2,0,-4], pos = 1
        Output: tail connects to node index 1
        Explanation: There is a cycle in the linked list, where tail connects to the second node.

        
        Example 2:

        Input: head = [1,2], pos = 0
        Output: tail connects to node index 0
        Explanation: There is a cycle in the linked list, where tail connects to the first node.


        Example 3:

        Input: head = [1], pos = -1
        Output: no cycle
        Explanation: There is no cycle in the linked list.
     */
}




/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */


 
 // Brute force

/*
NOTES & INTUITION (Brute force - HashSet of visited nodes):
- Walk the list and add each NODE (reference, not value) to a set.
- set.add() returns false the first time we see a node again -> that node is
  exactly where the cycle begins (first repeated node in traversal order).
- Reach null -> no cycle -> return null.
- Gotcha: needs `import java.util.HashSet` (named `map` but it is a set).
- Time: O(n), Space: O(n) for the set.
*/
// public class Solution {
//    public ListNode detectCycle(ListNode head) {
//        ListNode temp =head;
//        var map = new HashSet<Object>();
//          while(temp!=null){
//            if(!map.add(temp)){
//             return temp;
//            }
//            temp= temp.next;
//        }
//        return null;
//    }
// }






/*
NOTES & INTUITION (Floyd's tortoise & hare + find entry):
- Phase 1: slow moves 1, fast moves 2. If they meet -> cycle exists;
  if fast/fast.next hits null -> no cycle.
- Phase 2 (detect): start temp at head, keep slow at meeting point, move both
  1 step at a time; where they meet is the cycle start.
- Why: if a = dist head->start, b = start->meet, c = cycle length, then
  2(a+b) = a+b+k*c -> a = k*c - b, i.e. from the meeting point walking `a`
  steps lands back on the cycle start.
- Time: O(n), Space: O(1). Does not modify the list.
*/
//  class Solution {
//     public ListNode detectCycle(ListNode head) {
//         ListNode slow =head;
//         ListNode fast =head;
//         if(head==null) return null;
//         while(fast!=null && fast.next!=null){
//             slow = slow.next;
//             fast= fast.next.next;
//             if(slow==fast) return detect(head,slow);
//         }
//         return null;
        
        
//     }
//     ListNode detect(ListNode head, ListNode slow){
//         ListNode temp = head;
//         while(temp!=slow){
//             slow=slow.next;
//             temp =temp.next;
//         }
//         return temp;
//     }
// }




// Alternatively


/*
NOTES & INTUITION (Floyd's, split into hasCycle helper):
- Same math as above, just cleaner: hasCycle() returns the meeting node
  (or null if no cycle), then p1 = head, p2 = meeting node, step both by 1
  until p1 == p2 -> that node is the cycle entry.
- Edge cases: head == null or single node without cycle -> null.
- Time: O(n), Space: O(1).
*/
// public class Solution {
//     public ListNode detectCycle(ListNode head) {
//         if(head == null) return null;
//         ListNode node = hasCycle(head);
//         if(node == null) return null;
//         ListNode p1 = head;
//         ListNode p2 = node;
//         while(p1 != p2){
//             p1 = p1.next;
//             p2 = p2.next;
//         }
//         return p1;
//     }

//     private ListNode hasCycle(ListNode head){
//         ListNode fast = head;
//         ListNode slow = head;
//         while(fast != null && fast.next != null){
//             fast = fast.next.next;
//             slow = slow.next;
//             if(slow == fast){
//                 return slow;
//             }
//         }
//         return null;
//     }
// }