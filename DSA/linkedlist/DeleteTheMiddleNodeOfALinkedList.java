package DSA.linkedlist;

public class DeleteTheMiddleNodeOfALinkedList {
    /**
     * 
     * You are given the head of a linked list. Delete the middle node, and return the head of the modified linked list.

        The middle node of a linked list of size n is the ⌊n / 2⌋th node from the start using 0-based indexing, where ⌊x⌋ denotes the largest integer less than or equal to x.

        For n = 1, 2, 3, 4, and 5, the middle nodes are 0, 1, 1, 2, and 2, respectively.
        

        Example 1:


        Input: head = [1,3,4,7,1,2,6]
        Output: [1,3,4,1,2,6]
        Explanation:
        The above figure represents the given linked list. The indices of the nodes are written below.
        Since n = 7, node 3 with value 7 is the middle node, which is marked in red.
        We return the new list after removing this node. 


        Example 2:


        Input: head = [1,2,3,4]
        Output: [1,2,4]
        Explanation:
        The above figure represents the given linked list.
        For n = 4, node 2 with value 3 is the middle node, which is marked in red.


        Example 3:


        Input: head = [2,1]
        Output: [2]
        Explanation:
        The above figure represents the given linked list.
        For n = 2, node 1 with value 1 is the middle node, which is marked in red.
        Node 0 with value 2 is the only node remaining after removing node 1.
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
NOTES & INTUITION (Slow/fast to the middle, then "delete node" trick):
- slow +1, fast +2 from head -> when fast ends, slow is AT the middle (n/2).
- Since we have no prev pointer, copy slow.next.val into slow and skip
  slow.next (same trick as Delete Node in a Linked List).
- If slow is the tail (n == 2) there is no next to copy -> head.next = null.
- n == 1 (or null) -> return null.
- Time: O(n), Space: O(1).
*/
//  class Solution {
//     public ListNode deleteMiddle(ListNode head) {

//         if (head == null || head.next == null) {
//             return null;
//         }
//         ListNode slow = head;
//         ListNode fast = head;
//         while (fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         if (slow.next == null) {
//             head.next = null;
//             return head;
//         }
//         slow.val = slow.next.val;
//         slow.next = slow.next.next;

//         return head;
//     }
// }





// Alternative approach
/*
NOTES & INTUITION (Stop slow one node BEFORE the middle):
- Loop condition fast.next.next != null && fast.next.next.next != null makes
  slow stop at the node just before the middle, so we can unlink directly:
  slow.next = slow.next.next (true deletion, no value copying).
- Checked: n=2 -> deletes idx 1, n=3 -> idx 1, n=4 -> idx 2, n=5 -> idx 2.
- Same effect as starting fast = head.next.next with the usual condition.
- n <= 1 -> return null.
- Time: O(n), Space: O(1).
*/

//tutorial--> https://youtu.be/FrGKsNBaq_4?si=oVkSdbv_Sv-moVp-&t=5765
 
// class Solution {
//     public ListNode deleteMiddle(ListNode head) {

//     if (head == null || head.next == null) {
//             return null;
//         }
//         ListNode slow = head;
//         ListNode fast = head;
//         while (fast.next.next != null && fast.next.next.next!= null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }
       
//        slow.next = slow.next.next;

//         return head;
//     }
// }