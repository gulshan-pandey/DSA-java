package DSA.linkedlist;
public class MaximumTwinSumOfALinkedList {
    
    /**
     * In a linked list of size n, where n is even, the ith node (0-indexed) of the linked list is known as the twin of the (n-1-i)th node, if 0 <= i <= (n / 2) - 1.

        For example, if n = 4, then node 0 is the twin of node 3, and node 1 is the twin of node 2. These are the only nodes with twins for n = 4.
        The twin sum is defined as the sum of a node and its twin.

        Given the head of a linked list with even length, return the maximum twin sum of the linked list.

        

        Example 1:

        Input: head = [5,4,2,1]
        Output: 6
        Explanation:
        Nodes 0 and 1 are the twins of nodes 3 and 2, respectively. All have twin sum = 6.
        There are no other nodes with twins in the linked list.
        Thus, the maximum twin sum of the linked list is 6. 


        Example 2:

        Input: head = [4,2,2,3]
        Output: 7
        Explanation:
        The nodes with twins present in this linked list are:
        - Node 0 is the twin of node 3 having a twin sum of 4 + 3 = 7.
        - Node 1 is the twin of node 2 having a twin sum of 2 + 2 = 4.
        Thus, the maximum twin sum of the linked list is max(7, 4) = 7. 




        Example 3:

        Input: head = [1,100000]
        Output: 100001
        Explanation:
        There is only one node with a twin in the linked list having twin sum of 1 + 100000 = 100001.
     */
}






/*
NOTES & INTUITION (find middle + reverse second half + walk both halves):
- Twin of node i is node n-1-i -> i.e. the first half paired with the second half
  read BACKWARDS. Reversing the second half makes twins line up side by side.
- getMiddle: slow/fast pointers; for even n, slow stops at the 2nd middle (n/2),
  which is exactly the start of the second half.
- reverse: standard iterative prev/curr/next pointer reversal.
- Walk firstHalf and secondHalf together (secondHalf has n/2 nodes) and take max
  of the pair sums.
- Note: this modifies the input list (second half stays reversed).
- Time: O(n), Space: O(1). (Alternative: stack/array of values -> O(n) space.)
*/
// class Solution {
//     public int pairSum(ListNode head) {
//         if (head == null) return 0;

//         ListNode mid = getMiddle(head);

//         ListNode secondHalf = reverse(mid);

//         int maxPairSum = 0;
//         ListNode firstHalf = head;
//         while (secondHalf != null) {
//             maxPairSum = Math.max(maxPairSum, firstHalf.val + secondHalf.val);
//             firstHalf = firstHalf.next;
//             secondHalf = secondHalf.next;
//         }

//         return maxPairSum;
//     }

//     private ListNode getMiddle(ListNode head) {
//         ListNode slow = head, fast = head;
//         while (fast != null && fast.next != null) {
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow;
//     }

//     private ListNode reverse(ListNode head) {
//         ListNode prev = null;
//         while (head != null) {
//             ListNode nextNode = head.next;
//             head.next = prev;
//             prev = head;
//             head = nextNode;
//         }
//         return prev;
//     }
// }
