package DSA.trees;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class  LowestCommonAncestorOfABinarySearchTree{

    /*
    
    Given a binary search tree (BST), find the lowest common ancestor (LCA) node of two given nodes in the BST.

        According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”

        

        Example 1:


        Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
        Output: 6
        Explanation: The LCA of nodes 2 and 8 is 6.
        Example 2:


        Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
        Output: 2
        Explanation: The LCA of nodes 2 and 4 is 2, since a node can be a descendant of itself according to the LCA definition.
        Example 3:

        Input: root = [2,1], p = 2, q = 1
        Output: 2
        

        Constraints:

        The number of nodes in the tree is in the range [2, 105].
        -109 <= Node.val <= 109
        All Node.val are unique.
        p != q
        p and q will exist in the BST.
    */
    
    
}


// brute force 


/* NOTES & INTUITION
 * First DFS through the tree and store each node's parent; the root's parent is null.
 * Put p and all its ancestors into a set, then walk upward from q.
 * The first q-ancestor in p's set is the lowest shared ancestor.
 * This works for any binary tree, but uses O(n) time and O(n) extra space.
 */
class Solution {
    
    Map<Integer, TreeNode> map = new HashMap<>();

    public void dfs(TreeNode node, TreeNode parent) {

        if(node == null) return;

        map.put(node.val,parent);
        dfs(node.left, node);
        dfs(node.right, node);

    }


    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        dfs(root,null);

        Set<Integer> set = new HashSet<>();
        TreeNode curr = p;
        while(curr!= null){
            set.add(curr.val);
            curr = map.get(curr.val);
        }
        curr = q;
         while(curr!= null){
           if( set.contains(curr.val)) return curr;
            curr = map.get(curr.val);
        }
        return null;
        
    }
}





// by taking the advantage of BST property, we can find the LCA in O(h) time and O(1) space.


/* NOTES & INTUITION
 * Compare p and q with the current node and use BST ordering to choose a subtree.
 * If both are smaller, recurse left; if both are larger, recurse right.
 * If they split across the current node, or one equals it, current is the LCA.
 * The recursive calls return the answer directly: O(h) time and O(h) call-stack space.
 */
// class Solution {
//     public TreeNode dfs(TreeNode root, TreeNode p, TreeNode q){
//         if( root == null) return null;  
//         else if((q.val > root.val && p.val< root.val) || (p.val > root.val && q.val< root.val)) return root;
//         else if(p.val < root.val && q.val< root.val) {
//             return dfs(root.left,p,q);
//         }
//         else if(p.val > root.val && q.val> root.val) {
//             return dfs(root.right,p,q);
//         }
//         else if(p.val == root.val) return p;
//         return q;
//     }

//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         return dfs(root,p,q);
//     }
// }





// more simplified version of the above code





/* NOTES & INTUITION
 * If both values are smaller, their LCA must be in the left subtree; if both are larger, go right.
 * Otherwise they split here, or one is current, so current is the LCA.
 * This works because BST ordering keeps each value entirely on its own side of a node.
 * Time O(h), recursion space O(h); h is the tree height.
 */
// class Solution {

//     public TreeNode dfs(TreeNode root, TreeNode p, TreeNode q) {

//         if (root == null) return null;

//         if (p.val < root.val && q.val < root.val) {
//             return dfs(root.left, p, q);
//         }

//         if (p.val > root.val && q.val > root.val) {
//             return dfs(root.right, p, q);
//         }

//         return root;
//     }

//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         return dfs(root, p, q);
//     }
// }





// iteratively



/* NOTES & INTUITION
 * Repeat the BST comparison in a loop, moving left or right while both nodes are on that side.
 * The first split point (including when one node equals it) is the LCA.
 * No parent map or recursion is needed; time O(h) and O(1) extra space.
 * A balanced BST takes O(log n); a skewed BST can take O(n).
 */
// class Solution {
//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         TreeNode node = root;
//         while( node != null){
//             if(p.val < node.val && q.val<node.val){
//                 node = node.left;
//             }
//             else if(p.val > node.val && q.val> node.val){
//                 node = node.right;
//             }

//             else return node; 
//         }
//         return null;
//     }
// }