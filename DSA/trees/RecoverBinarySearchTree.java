package DSA.trees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecoverBinarySearchTree {
    
    /*
    You are given the root of a binary search tree (BST), where the values of exactly two nodes of the tree were swapped by mistake. Recover the tree without changing its structure.

 

    Example 1:


    Input: root = [1,3,null,null,2]
    Output: [3,1,null,null,2]
    Explanation: 3 cannot be a left child of 1 because 3 > 1. Swapping 1 and 3 makes the BST valid.
    Example 2:


    Input: root = [3,1,4,null,null,2]
    Output: [2,1,4,null,null,3]
    Explanation: 2 cannot be in the right subtree of 3 because 2 < 3. Swapping 2 and 3 makes the BST valid.
    

    Constraints:

    The number of nodes in the tree is in the range [2, 1000].
    -231 <= Node.val <= 231 - 1
    

    Follow up: A solution using O(n) space is pretty straight-forward. Could you devise a constant O(1) space solution?
    */

}



 // brute force approach in which 2 dfs is being done, 1st is for storing the values in a list and 2nd is for replacing the values in the tree with sorted values 

 
/* NOTES & INTUITION
 * A BST's inorder values should be sorted. First collect all values, then sort them.
 * A second inorder pass writes the sorted values back into the existing nodes.
 * This fixes swapped values without changing the tree shape, but uses O(n) list space.
 * Time O(n log n) because of sorting; each traversal is O(n).
 */

class Solution {
    List<Integer> list = new ArrayList<>();
    int index =0;
    public void dfs(TreeNode node){
        if(node == null) return;
        dfs(node.left);
        list.add(node.val);
        dfs(node.right);
    }
    public void dfs2(TreeNode node){
        if(node == null) return ;
        dfs2(node.left);
        node.val=list.get(index++);
        dfs2(node.right);
    }
    public void recoverTree(TreeNode root) {
        dfs(root);
        Collections.sort(list);
        System.out.println(list);
        dfs2(root);
    }
}





// O(h) space but generally we dont consider the recursive stack space as the space complexity so the space is O(1)

/* NOTES & INTUITION
 * Inorder traversal should increase. A swapped pair creates one or two places where `prev.val > node.val`.
 * At the first inversion, save `prev` as the first misplaced node; each inversion updates the second node to `node`.
 * Adjacent swapped nodes cause one inversion; separated nodes cause two, and the same first/last rule finds both.
 * Swap the saved nodes after traversal. Time O(n), recursion space O(h).
 */

// class Solution {
//     TreeNode first = null;
//     TreeNode second = null;
//     TreeNode prev = null;
//     public void dfs(TreeNode node){
//         if(node == null) return ;
//           dfs(node.left);
//         if(prev != null && prev.val > node.val){
//             if(first == null) {
//                 first = prev;
//             }
//             second = node;
//         }
//             prev = node;
//          dfs(node.right);

//     }
    
    
//     public void recoverTree(TreeNode root) {
//         dfs(root);
//         int temp = first.val;
//         first.val = second.val;
//         second.val = temp;

        
//     }
// }








// by morris traversal



/* NOTES & INTUITION
 * Use the same inorder inversion check, but Morris traversal replaces recursion with temporary predecessor threads.
 * On the first visit, create a return link and go left; on the second, remove it and process the current node.
 * Track the first and second nodes where inorder order decreases, then swap their values after the full walk.
 * Finish traversal to restore every temporary link. Time O(n), O(1) extra space.
 */

// class Solution {

//     public void recoverTree(TreeNode root) {

//         TreeNode first = null;
//         TreeNode second = null;
//         TreeNode prev = null;

//         TreeNode curr = root;

//         while (curr != null) {

//             if (curr.left == null) {

//                 // Process current node
//                 if (prev != null && prev.val > curr.val) {

//                     if (first == null) {
//                         first = prev;
//                     }

//                     second = curr;
//                 }

//                 prev = curr;
//                 curr = curr.right;

//             } else {

//                 // Find inorder predecessor
//                 TreeNode predecessor = curr.left;

//                 while (predecessor.right != null &&
//                        predecessor.right != curr) {

//                     predecessor = predecessor.right;
//                 }

//                 if (predecessor.right == null) {

//                     // Create temporary thread
//                     predecessor.right = curr;
//                     curr = curr.left;

//                 } else {

//                     // Remove temporary thread
//                     predecessor.right = null;

//                     // Process current node
//                     if (prev != null && prev.val > curr.val) {

//                         if (first == null) {
//                             first = prev;
//                         }

//                         second = curr;
//                     }

//                     prev = curr;
//                     curr = curr.right;
//                 }
//             }
//         }

//         // Swap misplaced values
//         int temp = first.val;
//         first.val = second.val;
//         second.val = temp;
//     }
// }
