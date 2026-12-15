package DSA.linkedlist;
public class LinkedListCycle {
    /**
     * 
     * Given head, the head of a linked list, determine if the linked list has a cycle in it.

        There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the next pointer. Internally, pos is used to denote the index of the node that tail's next pointer is connected to. Note that pos is not passed as a parameter.

        Return true if there is a cycle in the linked list. Otherwise, return false.

        

        Example 1:

        Input: head = [3,2,0,-4], pos = 1
        Output: true
        Explanation: There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).


        Example 2:

        Input: head = [1,2], pos = 0
        Output: true
        Explanation: There is a cycle in the linked list, where the tail connects to the 0th node.


        Example 3:

        Input: head = [1], pos = -1
        Output: false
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

// Intuition -> use slow and fast to detect the cycle in the LL

/*
NOTES & INTUITION (Floyd's tortoise and hare):
- slow moves 1 step, fast moves 2. If there's a cycle, fast enters it and gains
  1 node per step on slow, so they must meet -> return true.
- No cycle -> fast reaches the end (fast.next or fast.next.next is null) -> false.
- head == null check first; loop condition guards fast.next.next from NPE.
- Compare node references (slow == fast), not values.
- Note: `public class Solution` would clash with the public class in this file
  if uncommented here (fine on LeetCode).
- Time: O(n), Space: O(1). (Alt: HashSet of visited nodes -> O(n) space.)
*/

// public class Solution {
//     public boolean hasCycle(ListNode head) {
//         if(head==null) return false;
//         ListNode slow = head;
//         ListNode fast = head;
//         while(fast.next!=null && fast.next.next!=null){
//             slow = slow.next;
//             fast= fast.next.next;
//             if(slow==fast) return true;
//         }
//         return false;
//     }
// }