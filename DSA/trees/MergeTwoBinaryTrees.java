package DSA.trees;

public class MergeTwoBinaryTrees {
    /**
     You are given two binary trees root1 and root2.

        Imagine that when you put one of them to cover the other, some nodes of the two trees are overlapped while the others are not. You need to merge the two trees into a new binary tree. The merge rule is that if two nodes overlap, then sum node values up as the new value of the merged node. Otherwise, the NOT null node will be used as the node of the new tree.

        Return the merged tree.

        Note: The merging process must start from the root nodes of both trees.

        

        Example 1:


        Input: root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
        Output: [3,4,5,5,4,null,7]
        Example 2:

        Input: root1 = [1], root2 = [1,2]
        Output: [2,2]
        

        Constraints:

        The number of nodes in both trees is in the range [0, 2000].
        -104 <= Node.val <= 104
     */
}





/*
NOTES & INTUITION  (Approach 1: recursive DFS, builds a NEW tree)
1. Walk both trees together in preorder, always moving to the same position (left with left,
   right with right).
2. Base cases are the key:
   - both null  -> null
   - one null   -> return the other one (its whole subtree is reused as is)
3. Both present -> new TreeNode(root1.val + root2.val), then recurse for left and right.
4. Only the overlapping part is copied. Non-overlapping subtrees are shared with the input,
   so the result is not a fully independent tree.
Time: O(min(N1, N2)) (only the overlapping nodes are visited)
Space: O(min(H1, H2)) recursion stack + new nodes for the overlap
*/

// class Solution {
//     public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {

//         if(root1 == null  && root2 == null) {
//             return null;
//         }else if (root1 == null) return root2;
//         else if(root2 == null ) return root1;

//         TreeNode node = new TreeNode(root1.val + root2.val);

//         node.left = mergeTrees(root1.left, root2.left);
//         node.right = mergeTrees(root1.right, root2.right);
//         return node;
        
//     }
// }




// slightlyy optimized version of the above code

/*
NOTES & INTUITION  (Approach 2: recursive DFS, merges IN PLACE into root1)
1. Same recursion as Approach 1. The difference: no new node is created. root1 is reused,
   root1.val += root2.val, and its children are reassigned with the merged subtrees.
2. The "both null" check is not needed: if root1 == null we return root2, and that is
   already null when both are null. Two base cases cover all three situations.
3. Trade-off: it modifies the input tree (root1). That's fine on LeetCode, but say so in an
   interview, and use Approach 1 if the inputs must stay unchanged.
Difference from Approach 1: same time and recursion stack, but no extra nodes (O(1) extra
memory besides the stack), at the cost of changing root1.
*/
class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {

     if(root1 == null) return root2;
     if(root2 == null) return root1;

     root1.val = root1.val + root2.val;
    root1.left = mergeTrees(root1.left, root2.left);
    root1.right = mergeTrees(root1.right, root2.right);

    return root1;
        
    }
}




