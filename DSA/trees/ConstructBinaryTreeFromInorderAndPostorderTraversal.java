package DSA.trees;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal {
    /*
       Given two integer arrays inorder and postorder where inorder is the inorder traversal of a binary tree and postorder is the postorder traversal of the same tree, construct and return the binary tree.

        

        Example 1:


        Input: inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
        Output: [3,9,20,null,null,15,7]
        Example 2:

        Input: inorder = [-1], postorder = [-1]
        Output: [-1]
        

        Constraints:

        1 <= inorder.length <= 3000
        postorder.length == inorder.length
        -3000 <= inorder[i], postorder[i] <= 3000
        inorder and postorder consist of unique values.
        Each value of postorder also appears in inorder.
        inorder is guaranteed to be the inorder traversal of the tree.
        postorder is guaranteed to be the postorder traversal of the tree.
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
 * - Map each inorder value to its index to locate each root's split in O(1).
 * - Start at the end of postorder: the last value is the root, so decrement the shared index as nodes are used.
 * - The root's inorder index divides the current range into left and right subtree ranges.
 * - Reverse postorder visits root, right, then left, so build the right subtree before the left.
 * - An empty inorder range (`left > right`) returns null; otherwise recurse and attach both children.
 * - Each value is processed once: O(n) time and O(n) map/recursion space. Values must be unique.
 */
class Solution {
    int idx = 0;
    Map <Integer, Integer> map = new HashMap<>();

    public TreeNode dfs(int[]postorder, int left, int right){
        if(right<left) return null;

        TreeNode node = new TreeNode(postorder[idx--]);
        int inorderidx = map.get(node.val);
    
        node.right = dfs(postorder, inorderidx+1, right);
        node.left = dfs(postorder,left, inorderidx-1);

        return node;

    }
     
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i =0; i< inorder.length  ; i++){
            map.put(inorder[i], i);
        }
        idx = postorder.length-1;

        return dfs(postorder, 0, idx);
    }
}