package DSA.trees;

public class SearchInBinarySearchTree {
    /*
    You are given the root of a binary search tree (BST) and an integer val.

    Find the node in the BST that the node's value equals val and return the subtree rooted with that node. If such a node does not exist, return null.

    

    Example 1:


    Input: root = [4,2,7,1,3], val = 2
    Output: [2,1,3]
    Example 2:


    Input: root = [4,2,7,1,3], val = 5
    Output: []
    

    Constraints:

    The number of nodes in the tree is in the range [1, 5000].
    1 <= Node.val <= 107
    root is a binary search tree.
    1 <= val <= 107
    */
}




/**
 * NOTES & INTUITION
 * - Compare `val` with the current node's value.
 * - If `val` is larger, search only the right subtree; if smaller, search only the left.
 * - BST ordering lets each comparison discard the other subtree.
 * - If values match, return that node; if the search reaches null, the value is absent.
 * - Time and recursive space are O(h), where h is tree height (O(log n) balanced, O(n) worst case).
 */class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null) return null;
        
        if(root.val <val){
            return searchBST(root.right,val);
        }else if(root.val >val){
           return  searchBST(root.left,val);
        }
        else if(root.val == val) return root;

        return null;
    }

}