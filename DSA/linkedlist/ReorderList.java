package DSA.linkedlist;
public class  ReorderList {
    /**
     * You are given the head of a singly linked-list. The list can be represented as:

        L0 → L1 → … → Ln - 1 → Ln
        Reorder the list to be on the following form:

        L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …
        You may not modify the values in the list's nodes. Only nodes themselves may be changed.

        

        Example 1:


        Input: head = [1,2,3,4]
        Output: [1,4,2,3]

        

        Example 2:

        Input: head = [1,2,3,4,5]
        Output: [1,5,2,4,3]
        
     * 
     */
}



/**
 * Approach:
 * 
 *  1. Find the middle of the list by slow, fast approach
 *  2. Reverse the second half of the list
 *  3. Merge the two halves accordingly
 */
/*
NOTES & INTUITION (middle + reverse + merge):
- Pattern L0,Ln,L1,Ln-1... = first half interleaved with REVERSED second half.
- slow/fast from head: slow ends at the middle (for even length, the 2nd of the
  two middles), so the first half is equal or 1 longer than the second.
- slow.next = null splits the halves - forgetting this creates a cycle.
- Merge stops when `second` is null (second half is the shorter one).
- e.g. [1,2,3,4] -> halves [1,2,3] and [4] -> 1,4,2,3.
- 0/1 node -> nothing to do. In-place: only links change, not values.
- Time: O(n), Space: O(1).
*/


// class Solution {
//     public void reorderList(ListNode head) {
//         if (head == null || head.next == null) return;

//         ListNode slow =head;
//         ListNode fast = head;
        
//         while(fast!=null && fast.next!=null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }

//         ListNode prev = null;
//         ListNode curr = slow.next;
//         slow.next =null;        // Break the link between the two halves

//         while(curr!=null){      // Reverse the second half of the list
//             ListNode next = curr.next;
//             curr.next =prev;
//             prev = curr;
//             curr = next;
//         }

//         ListNode first = head;
//         ListNode second = prev;

//         while(second!=null){            // merging
//             ListNode temp1 =first.next;
//             ListNode temp2 =second.next;

//             first.next = second;
//             second.next =temp1;

//             first = temp1;
//             second = temp2;

//         }


//     }
// }