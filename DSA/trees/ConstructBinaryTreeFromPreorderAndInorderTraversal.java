package DSA.trees;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromPreorderAndInorderTraversal {
    /*
    Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the binary tree.

 

    Example 1:


    Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
    Output: [3,9,20,null,null,15,7]
    Example 2:

    Input: preorder = [-1], inorder = [-1]
    Output: [-1]
    

    Constraints:

    1 <= preorder.length <= 3000
    inorder.length == preorder.length
    -3000 <= preorder[i], inorder[i] <= 3000
    preorder and inorder consist of unique values.
    Each value of inorder also appears in preorder.
    preorder is guaranteed to be the preorder traversal of the tree.
    inorder is guaranteed to be the inorder traversal of the tree.
    */
}






/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 
/**
 * NOTES & INTUITION
 * - Store each value's index in inorder in a HashMap, so the root's position is found in O(1).
 * - Start with the full inorder range; the next preorder value is always the root of that range.
 * - Advance the shared preorder index as each root is created, so recursive calls consume preorder in order.
 * - The root's inorder index divides the range into left and right subtree ranges.
 * - Recursively build those ranges; an empty range has no node and returns null.
 * - Each value is processed once: O(n) time, with O(n) map and recursion space. Values must be unique.
 */
class Solution {
    Map<Integer,Integer> map = new HashMap<>();
    int preorderidx =0;

    public TreeNode build(int[] preorder, int left, int right){
        if(right<left) return null;

        TreeNode root = new TreeNode(preorder[preorderidx++]);

        int inorderidx = map.get(root.val);

        root.left = build(preorder,left, inorderidx-1);
        root.right = build(preorder,inorderidx+1, right);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i<inorder.length; i++){
            map.put(inorder[i], i);
        }

        return build(preorder,0, inorder.length-1);
        
    }
}
