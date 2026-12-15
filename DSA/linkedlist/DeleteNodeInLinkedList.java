package DSA.linkedlist;

public class DeleteNodeInLinkedList {
    /**
     * 
     * There is a singly-linked list head and we want to delete a node node in it.

        You are given the node to be deleted node. You will not be given access to the first node of head.

        All the values of the linked list are unique, and it is guaranteed that the given node node is not the last node in the linked list.

        Delete the given node. Note that by deleting the node, we do not mean removing it from memory. We mean:

        The value of the given node should not exist in the linked list.
        The number of nodes in the linked list should decrease by one.
        All the values before node should be in the same order.
        All the values after node should be in the same order.
        Custom testing:

        For the input, you should provide the entire linked list head and the node to be given node. node should not be the last node of the list and should be an actual node in the list.
        We will build the linked list and pass the node to your function.
        The output will be the entire list after calling your function.
        

        Example 1:


        Input: head = [4,5,1,9], node = 5
        Output: [4,1,9]
        Explanation: You are given the second node with value 5, the linked list should become 4 -> 1 -> 9 after calling your function.


        Example 2:


        Input: head = [4,5,1,9], node = 1
        Output: [4,5,9]
        Explanation: You are given the third node with value 1, the linked list should become 4 -> 5 -> 9 after calling your function.
     */
}




// the intuition is to replace the value of the node with the value of the next node and delete the next node!!!


/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */


/*
NOTES & INTUITION (Copy next value, skip next node):
- No access to head/previous node, so we can't unlink `node` itself.
- Instead make `node` look like its next node (copy val), then unlink the
  next node: node.next = node.next.next.
- Works only because the node is guaranteed NOT to be the tail.
- Time: O(1), Space: O(1).
*/
// class Solution {
//     public void deleteNode(ListNode node) {
//         node.val = node.next.val;
//         node.next=node.next.next;
//     }
// }
