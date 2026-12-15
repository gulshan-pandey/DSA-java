package DSA.linkedlist;
public class MiddleOfTheLinkedList {
    /**
     * 
     * Given the head of a singly linked list, return the middle node of the linked list.

        If there are two middle nodes, return the second middle node.

        

        Example 1:


        Input: head = [1,2,3,4,5]
        Output: [3,4,5]
        Explanation: The middle node of the list is node 3.
        Example 2:


        Input: head = [1,2,3,4,5,6]
        Output: [4,5,6]
        Explanation: Since the list has two middle nodes with values 3 and 4, we return the second one.
     */
}


/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */



/*
NOTES & INTUITION (slow/fast pointers):
- fast jumps 2 nodes per step, slow jumps 1 -> when fast can't move further,
  slow is at the middle.
- `fast != null && fast.next != null`: for even length this stops with slow at
  the SECOND middle, which is exactly what the problem asks for.
  (Use fast.next != null && fast.next.next != null to get the FIRST middle.)
- Returns the node itself (the list from middle onwards).
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public ListNode middleNode(ListNode head) {
        
//         ListNode slow=head;
//         ListNode fast=head;
//         while(fast!=null && fast.next!=null){
//             slow=slow.next;
//             fast=fast.next.next;
//         }
        
//         return slow;
//     }
// }