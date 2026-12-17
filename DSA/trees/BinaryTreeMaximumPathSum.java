package DSA.trees;

public class BinaryTreeMaximumPathSum {
    /*
    A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.

    The path sum of a path is the sum of the node's values in the path.

    Given the root of a binary tree, return the maximum path sum of any non-empty path.

    

    Example 1:


    Input: root = [1,2,3]
    Output: 6
    Explanation: The optimal path is 2 -> 1 -> 3 with a path sum of 2 + 1 + 3 = 6.
    Example 2:


    Input: root = [-10,9,20,null,null,15,7]
    Output: 42
    Explanation: The optimal path is 15 -> 20 -> 7 with a path sum of 15 + 20 + 7 = 42.
    */
}


/*
NOTES & INTUITION (DFS, children first):
- At every node, ask: "What if the best path goes through me?"
  Best path here = left side + me + right side. Compare it with maxval.
- But when returning to the parent, send only ONE side (me + bigger side).
  A path can't split into two branches, so the parent can't use both.
- If a side's sum is negative, treat it as 0 (just don't take that side).
- Start maxval at Integer.MIN_VALUE, not 0, because all nodes can be negative
  (e.g. [-3] -> answer is -3).
- Same idea as Diameter of Binary Tree: update the answer with both sides,
  return one side.
- Time: O(n). Space: O(h) for recursion.
*/


class Solution {

    int maxval = Integer.MIN_VALUE;

    public int dfs(TreeNode node) {

        if (node == null) return 0;

       int lmax = Math.max(dfs(node.left), 0);
        int rmax = Math.max(dfs(node.right), 0);

        // Maximum complete path through current node
        maxval = Math.max(maxval, node.val + lmax + rmax);

        // Return only one side to the parent
        return node.val + Math.max(0, Math.max(lmax, rmax));
    }

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return maxval;
    }
}

