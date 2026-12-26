package DSA.trees;

import java.util.Arrays;

public class ConstructBinarySearchTreeFromPreorderTraversal {
    
    /*
    Given an array of integers preorder, which represents the preorder traversal of a BST (i.e., binary search tree), construct the tree and return its root.

    It is guaranteed that there is always possible to find a binary search tree with the given requirements for the given test cases.

    A binary search tree is a binary tree where for every node, any descendant of Node.left has a value strictly less than Node.val, and any descendant of Node.right has a value strictly greater than Node.val.

    A preorder traversal of a binary tree displays the value of the node first, then traverses Node.left, then traverses Node.right.

    

    Example 1:


    Input: preorder = [8,5,1,7,10,12]
    Output: [8,5,10,1,7,null,12]
    Example 2:

    Input: preorder = [1,3]
    Output: [1,null,3]
    

    Constraints:

    1 <= preorder.length <= 100
    1 <= preorder[i] <= 1000
    All the values of preorder are unique. */
}



// O(n2) approach



/* NOTES & INTUITION
 * Preorder starts with the root, followed by all left-subtree values, then all right-subtree values.
 * Scan for the first value greater than the root; that is where the right subtree begins.
 * Copy the two parts and repeat recursively; an empty part becomes null.
 * Repeated scans and array copies make this O(n^2) time in the worst case.
 * Recursive calls can also keep many copied arrays alive; recursion depth is O(h).
 */

class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        
        return helper(preorder);
    }
       public TreeNode helper(int[] preorder){

            if(preorder.length==0) return null;

            int i;
            for( i=0; i<preorder.length; i++){
                if(preorder[i]>preorder[0]) break;
            }
            TreeNode node = new TreeNode(preorder[0]);
            int[] left = Arrays.copyOfRange(preorder, 1, i);
            int[] right = Arrays.copyOfRange(preorder, i, preorder.length);
            node.left = helper(left);
            node.right= helper(right);

            return node;
        }
}









/* NOTES & INTUITION
 * Preorder is root, left, right, so the next unused value is the next node to build.
 * Think of `upperBound` as the biggest value allowed in this subtree.
 * If the next value is bigger, it belongs outside this subtree: return without advancing the index.
 * Build the left subtree with the root's value as its bound, then build the right subtree with the old bound.
 * Each value is consumed once: O(n) time and O(h) recursion space.
 */

// class Solution {
//     int index = 0;

//     public TreeNode bstFromPreorder(int[] preorder) {
//         return buildTree(preorder, Integer.MAX_VALUE);
//     }

//     private TreeNode buildTree(int[] preorder, int upperbound) {
//         if (index == preorder.length ) {
//             return null;
//         }
//         if (preorder[index] > upperbound) return null;
        
//         TreeNode root = new TreeNode(preorder[index++]);
//         root.left = buildTree(preorder, root.val);
//         root.right = buildTree(preorder, upperbound);
        
//         return root;
//     }
// }










/* NOTES & INTUITION
 * A BST's inorder traversal is sorted, so sorting a copy of preorder gives the inorder sequence.
 * The map finds each root's inorder position, which splits its left and right subtree ranges.
 * Unique values are needed so each root maps to one clear split.
 * Sorting is O(n log n), tree construction is O(n), and map space is O(n) plus O(h) recursion.
 * Keep the range convention consistent: this code starts with right = length but otherwise uses inclusive bounds.
 */

// class Solution {
//     int index = 0;
//     Map<Integer, Integer> map = new HashMap<>();

//     public TreeNode bstFromPreorder(int[] preorder) {
        
//     int[] inorder = preorder.clone();  
//      Arrays.sort(inorder);
//      for(int i =0; i<inorder.length ; i++){
//         map.put(inorder[i],i);
//      }
//         return dfs(preorder,0,preorder.length);

//     }

//     private TreeNode dfs(int[] preorder, int left,  int right) {
        
//         if(left> right || index>=preorder.length ) return null;

//         TreeNode node = new TreeNode(preorder[index++]);
//         int i = map.get(node.val);

//         node.left = dfs(preorder,left,i-1);
//         node.right = dfs(preorder,i+1,right);
//         return node;
        
//     }
// }

