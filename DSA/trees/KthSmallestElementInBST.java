package DSA.trees;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallestElementInBST {
    /*
    Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.

    

    Example 1:


    Input: root = [3,1,4,null,2], k = 1
    Output: 1
    Example 2:


    Input: root = [5,3,6,2,4,null,null,1], k = 3
    Output: 3
    

    Constraints:

    The number of nodes in the tree is n.
    1 <= k <= n <= 104
    0 <= Node.val <= 104
    

    Follow up: If the BST is modified often (i.e., we can do insert and delete operations) and you need to find the kth smallest frequently, how would you optimize?
    */






/* NOTES & INTUITION
 * Inorder traversal of a BST visits values in ascending order.
 * Use a stack to simulate inorder, store all values, then return index k - 1.
 * Time O(n); O(n) result storage and O(h) stack space.
 */
// class Solution {
//     public int kthSmallest(TreeNode root, int k) {
//         List<Integer> ans = new ArrayList<>();
//         Stack<TreeNode> stack = new Stack<>();
//         TreeNode node = root;
//         while(node!= null || !stack.isEmpty()){
//             while(node!= null){
//                 stack.push(node);
//                 node =  node.left;
//             }
//             node = stack.pop();
//             ans.add(node.val);
//             node = node.right;
            
//         }

//        return ans.get(k-1);
//     }
// }




/* NOTES & INTUITION
 * Recursively visit left, node, then right to collect values in sorted order.
 * Return the value at index k - 1 after traversal.
 * Time O(n); O(n) list space and O(h) recursion space.
 */
// class Solution {
//     List<Integer> ans = new ArrayList<>();
//     public void dfs(TreeNode node){
//         if( node == null ) return;
//         dfs(node.left);
//         ans.add(node.val);
//         dfs(node.right);
//     }
//     public int kthSmallest(TreeNode root, int k) {
//         dfs(root);
    
//         return ans.get(k-1);
//     }
// }


/* NOTES & INTUITION
 * Count nodes as recursive inorder visits them; the kth visit is the answer.
 * This avoids storing a list, using O(h) recursion space.
 * The current recursion can continue after finding k because the result is not propagated upward.
 */
// class Solution {
//     int counter = 0;
//     int ans;

//     public void dfs(TreeNode node, int k) {
//         if (node == null) return;

//         dfs(node.left, k);

//         counter++;
//         if (counter == k) {
//             ans = node.val;
//             return;
//         }

//         dfs(node.right, k);
//     }

//     public int kthSmallest(TreeNode root, int k) {
//         dfs(root, k);
//         return ans;
//     }
// }






/* NOTES & INTUITION
 * Morris traversal uses temporary predecessor links to perform inorder without a stack.
 * Remove each link when revisiting its node; this uses O(1) extra space and O(n) time.
 * The current early return can leave temporary links behind; finish traversal to restore the tree.
 */
// by morris traversal 

class Solution {
    int count =0;
  public int kthSmallest(TreeNode root, int k) {
       
       TreeNode curr = root;

       while(curr != null){

            if(curr.left== null){
                if( count == k-1) return curr.val;
                count++;
                curr = curr.right;
            }else{
                TreeNode prev = curr.left;

                while(prev.right != null && prev.right != curr){
                    prev = prev.right;
                }

                if(prev.right == null){
                    prev.right = curr;
                    curr = curr.left;
                }else{
                    prev.right = null;
                    if( count == k-1) return curr.val;
                    count++;
                    curr = curr.right;
                }
            }
       }

       return -1;


       
    }
}





// priority queue approach


// class Solution {
//   public int kthSmallest(TreeNode root, int k) {
//         PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

//         traverse(root,k, pq);


//         return  pq.peek();

//     }
//     public void traverse(TreeNode root, int k, PriorityQueue pq){
//         if(root == null) return;

//         pq.add(root.val);
//         if(pq.size()>k) {
//             pq.poll();
//         }
//         traverse(root.left,k,pq);
//         traverse(root.right,k,pq);

//     }
// }


}