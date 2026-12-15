package DSA.linkedlist;

public class ReverseLinkedList {
    /**
     * Given the head of a singly linked list, reverse the list, and return the reversed list.

 

        Example 1:


        Input: head = [1,2,3,4,5]
        Output: [5,4,3,2,1]
        Example 2:


        Input: head = [1,2]
        Output: [2,1]
        Example 3:

        Input: head = []
        Output: []
 
     * 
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


//using recursion

/*
NOTES & INTUITION (recursion):
- Trust recursion: reverse(head.next) reverses the rest and returns its new
  head (`last` = old tail), which is the final answer passed all the way up.
- After the call, head.next is the TAIL of the reversed rest, so
  head.next.next = head attaches head behind it; head.next = null cuts the
  old forward link (else a 2-node cycle).
- Base case: empty or single node is already reversed.
- Time: O(n), Space: O(n) recursion stack (can overflow on huge lists).
*/

// class Solution {
//     public ListNode reverseList(ListNode head) {
//         return reverse(head);
//     }

//     private ListNode reverse(ListNode head) {                //base case
//         if (head == null || head.next == null)
//             return head;

//         ListNode last = reverse(head.next);
//         head.next.next = head;
//         head.next = null;

//         return last;
//     }
// }





/*
NOTES & INTUITION (iterative, head used as curr):
- Walk the list once flipping each arrow backwards.
- Save next BEFORE overwriting head.next, point head back to prev, then
  slide prev and head one step forward.
- When head becomes null, prev is the old tail = new head.
- Time: O(n), Space: O(1).
*/
// class Solution {                    //using 2pointers
//     public ListNode reverseList(ListNode head) {
//         ListNode prev = null;

//         while (head != null) {
//             ListNode next = head.next;
//             head.next = prev;
//             prev = head;
//             head = next;
//         }

//         return prev;
//     }
// }



/*
NOTES & INTUITION (iterative, prev / curr / Next):
- Exactly the same algorithm as above, just with an explicit `curr` instead
  of reusing `head` (clearer; the 3rd pointer is the temp `Next`).
- Order matters: save Next -> reverse link -> move prev -> move curr.
- Empty list -> loop never runs -> returns null.
- Time: O(n), Space: O(1).
*/
// class Solution {                 //using 3 pointers
//     public ListNode reverseList(ListNode head) {
//         ListNode prev = null;
//         ListNode curr = head;
//         while(curr!=null){
//             ListNode Next =curr.next;
//             curr.next=prev;
//             prev=curr;
//             curr= Next;
//         }
//     return prev;
//     }
// }
