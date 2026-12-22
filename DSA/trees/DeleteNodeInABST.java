package DSA.trees;

public class DeleteNodeInABST {
    /*
    Given a root node reference of a BST and a key, delete the node with the given key in the BST. Return the root node reference (possibly updated) of the BST.

        Basically, the deletion can be divided into two stages:

        Search for a node to remove.
        If the node is found, delete the node.
        

        Example 1:


        Input: root = [5,3,6,2,4,null,7], key = 3
        Output: [5,4,6,2,null,null,7]
        Explanation: Given key to delete is 3. So we find the node with value 3 and delete it.
        One valid answer is [5,4,6,2,null,null,7], shown in the above BST.
        Please notice that another valid answer is [5,2,6,null,4,null,7] and it's also accepted.

        Example 2:

        Input: root = [5,3,6,2,4,null,7], key = 0
        Output: [5,3,6,2,4,null,7]
        Explanation: The tree does not contain a node with value = 0.
        Example 3:

        Input: root = [], key = 0
        Output: []
        

        Constraints:

        The number of nodes in the tree is in the range [0, 104].
        -105 <= Node.val <= 105
        Each node has a unique value.
        root is a valid binary search tree.
        -105 <= key <= 105
        

        Follow up: Could you solve it with time complexity O(height of tree)?
        */
    }
    
    
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    
        TreeNode() {
        }
    
        TreeNode(int val) {
            this.val = val;
        }
    
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

/**
 * NOTES & INTUITION
 * - Compare `key` with the current value and recurse only into the BST side that can contain it.
 * - If the node is absent, recursion reaches null and returns null; the tree stays unchanged.
 * - If the matched node has at most one child, return its other child to take its place.
 * - With two children, copy the smallest value from the right subtree (the inorder successor).
 * - Delete that successor from the right subtree to avoid keeping a duplicate; `findmin` finds it by following left links.
 * - Search and deletion take O(h) time; recursive space is O(h), where h is tree height.
 */

class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return null;
        }
        if(root.val < key){
            root.right = deleteNode(root.right, key);
        }
        else if(root.val > key){
            root.left = deleteNode(root.left, key);
        }else{

            if(root.left== null){
                return root.right;
            }

            if(root.right == null){
                return root.left;
            }

            int successor = findmin(root.right);
            root.val = successor;
            root.right = deleteNode(root.right, successor);

        }
        return root;



    }
        public int findmin(TreeNode node){

            while(node.left!= null){
                node = node.left;
            }
            return node.val;
        }
}