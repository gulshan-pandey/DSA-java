package DSA.trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ValidateBinarySearchTree {
    /*
    Given the root of a binary tree, determine if it is a valid binary search tree (BST).

    A valid BST is defined as follows:

    The left subtree of a node contains only nodes with keys strictly less than the node's key.
    The right subtree of a node contains only nodes with keys strictly greater than the node's key.
    Both the left and right subtrees must also be binary search trees.
    

    Example 1:


    Input: root = [2,1,3]
    Output: true
    Example 2:


    Input: root = [5,1,4,null,null,3,6]
    Output: false
    Explanation: The root node's value is 5 but its right child's value is 4.
    

    Constraints:

    The number of nodes in the tree is in the range [1, 104].
    -231 <= Node.val <= 231 - 1
    */
}





/* NOTES & INTUITION
 * Pass each node the valid open range (min, max) inherited from its ancestors.
 * A value outside that range breaks the BST rule, even if it fits relative to its parent.
 * Tighten the range for left and right children; use long bounds to include int extremes.
 * Time O(n), recursion space O(h).
 */


// class Solution {
//     public boolean isValidBST(TreeNode root) {
//         long min = Long.MIN_VALUE; 
//         long max = Long.MAX_VALUE; 

//         return helper(root,min,max);
//     }

//     public boolean helper(TreeNode node, long min, long max){
//         if(node == null ) return true;
//         if(node.val<=min || node.val>=max) return false;


//         boolean left = helper(node.left, min,node.val);
//         boolean right = helper(node.right,node.val, max);

//         return left && right;

//     }
// } 
// 



/* NOTES & INTUITION
 * Inorder traversal of a BST must produce values in strictly increasing order.
 * Use a stack for inorder and compare each visited value with the previous one.
 * If previous >= current, the tree is invalid; otherwise all nodes pass and it is valid.
 * Time O(n), stack space O(h); only the previous value is needed, not a list.
 */


class Solution {
    public boolean isValidBST(TreeNode root) {

        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = root;
        long previous = Long.MIN_VALUE;

        while(node != null || !stack.isEmpty()){

            while(node != null){
                stack.push(node);
                node = node.left;
            }

            node = stack.pop();
            if(previous >= node.val) return false;
            previous = node.val;
            node = node.right;
        }

    
    return true;

    
    }
}