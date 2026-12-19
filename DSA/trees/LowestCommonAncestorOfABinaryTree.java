package DSA.trees;



public class LowestCommonAncestorOfABinaryTree {
    /*
    
    Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.

        According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”

        

        Example 1:


        Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
        Output: 3
        Explanation: The LCA of nodes 5 and 1 is 3.
        Example 2:


        Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
        Output: 5
        Explanation: The LCA of nodes 5 and 4 is 5, since a node can be a descendant of itself according to the LCA definition.
        Example 3:

        Input: root = [1,2], p = 1, q = 2
        Output: 1
        

        Constraints:

        The number of nodes in the tree is in the range [2, 105].
        -109 <= Node.val <= 109
        All Node.val are unique.
        p != q
        p and q will exist in the tree.

    */


    
}

/*
    Intuition & notes - recursive postorder:
    Each DFS call returns either p, q, or the LCA already found beneath the current node.
    If left and right both return a node, p and q are in different subtrees, so current node is their LCA.
    If one side returns null, pass the non-null result upward. Returning p or q also handles when one is an ancestor.
    Time: O(n). Extra space: O(h) for the recursion stack, where h is tree height.
*/


class Solution {
    TreeNode ans;
    
    public TreeNode dfs(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return null;
        }
        
        if(  root== p || root ==q){
            return root;
        }

        TreeNode left = dfs(root.left,p,q);
        TreeNode right = dfs(root.right,p,q);

        if(left != null && right != null) return root;
        else if(left == null) return right;
        return left;

    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return dfs(root,p,q);

    }

}







/*
    Intuition & notes - parent map and ancestor paths:
    Use DFS to record each node's parent, then walk from p and q upward to form their root paths.
    The first q ancestor also present in p's path is the lowest common ancestor.
    This code uses List.contains(), so path comparison is O(h^2) in the worst case; use a HashSet for O(h).
    Time here: O(n + h^2). Extra space: O(n) for the parent map and ancestor paths.
*/



// class Solution {

//     Map<Integer, TreeNode> map = new HashMap<>();

//     public void dfs(TreeNode node, TreeNode parent) {
//         if (node == null) return;

//         map.put(node.val, parent);

//         dfs(node.left, node);
//         dfs(node.right, node);
//     }

//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

//         dfs(root, null);

//         Set<TreeNode> ancestors = new HashSet<>();

//         while (p != null) {
//             ancestors.add(p);
//             p = map.get(p.val);
//         }

//         while (q != null) {
//             if (ancestors.contains(q)) {
//                 return q;
//             }

//             q = map.get(q.val);
//         }

//         return null;
//     }
// }

