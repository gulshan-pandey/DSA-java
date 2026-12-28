package DSA.trees;

public class LongestZigZagPathInABinaryTree {
    /*
    You are given the root of a binary tree.

        A ZigZag path for a binary tree is defined as follow:

        Choose any node in the binary tree and a direction (right or left).
        If the current direction is right, move to the right child of the current node; otherwise, move to the left child.
        Change the direction from right to left or from left to right.
        Repeat the second and third steps until you can't move in the tree.
        Zigzag length is defined as the number of nodes visited - 1. (A single node has a length of 0).

        Return the longest ZigZag path contained in that tree.

        

        Example 1:


        Input: root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]
        Output: 3
        Explanation: Longest ZigZag path in blue nodes (right -> left -> right).
        Example 2:


        Input: root = [1,1,1,null,1,null,null,1,1,null,1]
        Output: 4
        Explanation: Longest ZigZag path in blue nodes (left -> right -> left -> right).
        Example 3:

        Input: root = [1]
        Output: 0
        

        Constraints:

        The number of nodes in the tree is in the range [1, 5 * 104].
        1 <= Node.val <= 100
    */
}


 
/* NOTES & INTUITION
 * A ZigZag must alternate left and right; `steps` counts edges, matching the problem's length.
 * `goLeft` tells which child continues the current path. Continuing the opposite way adds one step.
 * The other child can still start a new path, so restart there with length 1 and the next direction set.
 * Start from the root in both directions so paths beginning either way are considered.
 * Update the maximum at every node; each node is visited a constant number of times.
 * Time O(n), recursion space O(h), where h is the tree height.
 */class Solution {
    int maxpath=0;
    public void traverse(TreeNode node,int steps, boolean goLeft){
        if(node == null)  {
            return;
        }


        if(goLeft == true){
            traverse(node.left, steps+1, false);
            traverse(node.right, 1, true);
        }else{
            traverse(node.right,steps+1, true);
            traverse(node.left,1, false);
        }
        maxpath = Math.max(steps, maxpath);
    }
    public int longestZigZag(TreeNode root) {
        traverse(root,0,true);
        traverse(root,0,false);
        return maxpath;
    }
}