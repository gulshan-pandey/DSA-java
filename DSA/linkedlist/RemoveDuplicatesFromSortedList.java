package DSA.linkedlist;
public class RemoveDuplicatesFromSortedList {
    /**
     * Given the head of a sorted linked list, delete all duplicates such that each element appears only once. Return the linked list sorted as well.

        

        Example 1:


        Input: head = [1,1,2]
        Output: [1,2]


        Example 2:


        Input: head = [1,1,2,3,3]
        Output: [1,2,3]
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

//----------------------Solution---------------
/*
NOTES & INTUITION (single pointer, skip equal next):
- Sorted list -> duplicates are adjacent.
- If node.next has the same value, unlink it (node.next = node.next.next) and
  stay on the same node (there may be more duplicates); else move forward.
- Only advance when the next value differs - that's the key trick.
- head == null -> return null.
- Time: O(n), Space: O(1).
*/

//  class Solution {
//     public ListNode deleteDuplicates(ListNode head) {
//         if(head==null) return head;
//         ListNode node = head;
//         while(node.next!=null){
//                 if(node.val == node.next.val){
//                     node.next = node.next.next;
//                 }else{
//                     node =node.next;
//                 }
//         }
//         return head;
//     }
// }




/*
NOTES & INTUITION (prev / curr two pointers):
- prev = last kept node, curr = node being checked.
- Same value -> unlink curr (prev.next = curr.next) and move curr ahead.
- Different value -> prev = curr.
- Caveat: the else-branch does NOT advance curr, so the next iteration compares
  prev with itself (equal) and that branch moves curr forward. It still gives
  the right answer, but it's an accidental extra step - cleaner to also do
  curr = curr.next in the else.
- Time: O(n), Space: O(1).
*/
// class Solution {
//     public ListNode deleteDuplicates(ListNode head) {
//         if(head==null) return head;
//         ListNode prev = head, curr =head.next;
//         while(curr!=null){
//             if(prev.val==curr.val){
//                 prev.next =curr.next;
//                 curr= curr.next;
//             }
//             else{
//                 prev = curr;
//             }
//         }
//         return head;
//     }
// }