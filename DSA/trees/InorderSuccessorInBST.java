package DSA.trees;

public class InorderSuccessorInBST {
    /*
    Given a root of BST with distinct values and a node k in it, find the inorder successor of k. If there is no successor, return -1.

        Examples :

        Input: root = [2, 1, 3], k = 2
        Output: 3 
        Explanation: The inorder traversal is 1 2 3, so the successor of 2 is 3.

        Input: root = [20, 8, 22, 4, 12, N, N, N, N, 10, 14], k = 8     
        Output: 10
        Explanation: The inorder traversal is 4 8 10 12 14 20 22, so the successor of 8 is 10.

        

        Constraints:

        1 ≤ size of binary tree ≤ 105
        -109 ≤ Node.data, k ≤ 109
        k must be present in BST

    */
}

class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};







/* NOTES & INTUITION
 * BST inorder order is sorted, so the successor is the next node visited after k.
 * Before k is found, `count` is 0; when k is visited, set it to 1 to mark “next node is the answer.”
 * At the next visit, save that node's value and stop the DFS by setting `count` to -1.
 * If traversal ends without another visit, k was the largest node and `ans` stays -1.
 * Time O(n) in the worst case; recursion space O(h), where h is tree height.
 */

class Solution {
    int count =0;
    int ans =-1;
    
    public void dfs(Node node, Node k){
        if(node == null || count ==-1) return ;
        
        dfs(node.left,k);
        if(count==1){
            ans = node.data;
            count=-1;
            return;
        }
        if(node.data == k.data) {
            count=1;
        }
        dfs(node.right,k);
        
        }
    public int inOrderSuccessor(Node root, Node k) {
        // code here
         dfs(root,k);
         return ans;
    }
}





// most optimal approach


/* NOTES & INTUITION
 * The successor is the smallest value greater than k, so search using BST ordering.
 * If current is smaller than k, go right; it cannot be the successor.
 * If current is greater than k, save it as a candidate and go left to look for a closer one.
 * When k is found, use the leftmost node in its right subtree if one exists; otherwise use the saved candidate.
 * If neither exists, k has no successor and the answer is -1.
 * Time O(h), extra space O(1), where h is tree height.
 */

// class Solution {

//   public int inOrderSuccessor(Node root, Node k) {
//     // code here
//     int ans = -1;
//     Node curr = root;
//     Node successor = null;

//     while (curr != null) {
//       if (curr.data < k.data) {
//         curr = curr.right;
//       } else if (curr.data > k.data) {
//         successor = curr;
//         if (curr.left != null) {
//           curr = curr.left;
//         }
//       } else {
//         if (curr.right != null) {
//           curr = curr.right;
//           while (curr.left != null) {
//             curr = curr.left;
//           }
//           return curr.data;
//         }
//         break;
//       }
//     }

//     if (successor == null)
//       return -1;
//     return successor.data;
//   }
// }

