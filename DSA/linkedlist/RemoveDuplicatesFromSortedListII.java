package DSA.linkedlist;
public class RemoveDuplicatesFromSortedListII {
    /**
     * 
     * Given the head of a sorted linked list, delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list. Return the linked list sorted as well.

 

        Example 1:


        Input: head = [1,2,3,3,4,4,5]
        Output: [1,2,5]




        Example 2:


        Input: head = [1,1,1,2,3]
        Output: [2,3]
     */
}



/**
 * Using count variable to avoid duplicacy
 */
/*
NOTES & INTUITION (dummy + count of repeats):
- Goal differs from part I: remove EVERY copy of a duplicated value, keep only
  values that appear exactly once.
- temp = tail of the result list (starts at dummy), temp2 = scanner.
- count > 0 means temp2's value repeated; when the value changes, attach temp2
  to the result only if count < 1 (it was unique), then reset count.
- After the loop the last node still needs the same check; finally
  temp.next = null cuts off any trailing duplicates.
- Dummy node handles the case where the head itself must be removed.
- Time: O(n), Space: O(1).
*/

// class Solution {
//     public ListNode deleteDuplicates(ListNode head) {
//         if (head == null || head.next == null) return head;  // Added null check

//         ListNode dummy = new ListNode(0);
//         dummy.next = head;
//         ListNode temp = dummy;
//         ListNode temp2 = dummy.next;
//         int count = 0;
//         while (temp2.next != null) {
//             if (temp2.val == temp2.next.val) {
//                 count++;
//                 temp2 = temp2.next;
//                 continue;
//             } else {
//                 if (count < 1) {
//                     temp.next = temp2;
//                     temp = temp.next;
//                 }
//                 temp2 = temp2.next;
//                 count = 0;
//             }

//         }
//         if(count<1){
//             temp.next = temp2;
//             temp=temp.next;
//         }
//         temp.next=null;
//         return dummy.next;

//     }
// }





//     Using Loop within loop to eleminate duplicates
/*
NOTES & INTUITION (dummy + prev, inner loop skips the whole run):
- prev = last node known to be unique (starts at dummy), curr = scanner.
- If curr.val == curr.next.val -> inner while moves curr to the LAST copy,
  then one more step past it; prev.next = curr drops the entire run.
  prev does NOT move (the new curr might also start a duplicate run).
- Else curr is unique -> prev = curr, curr = curr.next.
- Dummy needed because the head may be deleted (e.g. [1,1,1,2,3]).
- Time: O(n) (each node visited once overall), Space: O(1).
*/


// class Solution {
//     public ListNode deleteDuplicates(ListNode head) {
//         // Handle empty list or single node
//         if (head == null || head.next == null) return head;
        
//         ListNode dummy = new ListNode(0);
//         dummy.next = head;
//         ListNode prev = dummy;
//         ListNode curr = head;
        
//         while (curr != null && curr.next != null) {
//             // Start of duplicates
//             if (curr.val == curr.next.val) {
//                 // Skip all duplicates
//                 while (curr.next != null && curr.val == curr.next.val) {
//                     curr = curr.next;
//                 }
//                 // Move to next different value
//                 curr = curr.next;
//                 prev.next = curr;
//             } else {
//                 prev = curr;
//                 curr = curr.next;
//             }
//         }
        
//         return dummy.next;
//     }
// }
