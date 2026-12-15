package DSA.trees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeZigzagLevelOrderTraversal {
    /*
    Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).

        

        Example 1:


        Input: root = [3,9,20,null,null,15,7]
        Output: [[3],[20,9],[15,7]]
        Example 2:

        Input: root = [1]
        Output: [[1]]
        Example 3:

        Input: root = []
        Output: []
        

        Constraints:

        The number of nodes in the tree is in the range [0, 2000].
        -100 <= Node.val <= 100
    */

    /*
    INTUITION:
        - This is plain level order traversal (BFS) with one extra twist: the direction flips on every level.
        - Use a queue and process one level at a time by taking queue.size() at the start of the loop.
        - Collect that level's values left to right as usual.
        - A boolean flag (rev) tracks the direction. When it's true, add the level as is.
          When it's false, reverse the level first, then add it.
        - Flip the flag after each level so the direction alternates.

    NOTES:
        - Children are always added to the queue left then right. Only the output list
          of each level is reversed, never the traversal order itself.
        - Capturing size = queue.size() before the inner loop is what separates one level from the next.
        - Handle root == null first and return an empty list.
        - Time: O(n). Each node is visited once, and the reversals add up to O(n) in total.
          Space: O(w), where w is the maximum width of the tree (the queue size).
        - Alternative: use a Deque, or insert at index 0 (addFirst) on odd levels, to skip Collections.reverse.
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


class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        boolean rev = true;

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null) return ans;

        TreeNode node = root;
        queue.add(node);

        while(!queue.isEmpty()){
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for(int i =0; i<size; i++){
                node= queue.poll();
                level.add(node.val);
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);

            }

            if(rev){
                ans.add(level);
            }else{
                Collections.reverse(level);
                ans.add(level);
            }

            rev = !rev;
        }
        return ans;

    }
}