package DSA.trees;






public class FlattenBinaryTreeToLinkedList {

    /*
        Given the root of a binary tree, flatten the tree into a "linked list":

        The "linked list" should use the same TreeNode class where the right child pointer points to the next node in the list and the left child pointer is always null.
        The "linked list" should be in the same order as a pre-order traversal of the binary tree.
        

        Example 1:


        Input: root = [1,2,5,3,4,null,6]
        Output: [1,null,2,null,3,null,4,null,5,null,6]
        Example 2:

        Input: root = []
        Output: []
        Example 3:

        Input: root = [0]
        Output: [0]
        

        Constraints:

        The number of nodes in the tree is in the range [0, 2000].
        -100 <= Node.val <= 100
        

        Follow up: Can you flatten the tree in-place (with O(1) extra space)?
    */
    
}


/*
    Intuition & notes - DFS values, then rebuild:
    Preorder traversal already gives the required linked-list order: node, left, right.
    Store each value, then attach newly created nodes through right pointers and clear left pointers.
    Easy to understand, but it is not truly in-place because it uses O(n) memory and creates new nodes.
    Time: O(n). Extra space: O(n) for the list (plus O(h) recursive call stack).
*/

 
// class Solution {
//     List<Integer> ans = new ArrayList<>();

//     public void dfs(TreeNode node){

//         if(node== null) return;

//         ans.add(node.val);
//         dfs(node.left);
//         dfs(node.right);
//     }
//     public void flatten(TreeNode root) {

//         dfs(root);

//         TreeNode node = root;

//         for(int i = 1; i< ans.size();i++){  
//             node.right = new TreeNode(ans.get(i));
//             node.left = null;
//             node = node.right;
//         }

//     }
// }






/*
    Same but Alternative way

    Intuition & notes - DFS existing nodes, then relink:
    Again, collect nodes in preorder, but keep the original TreeNode objects rather than their values.
    Connect every node to the next preorder node using right, and set every left pointer to null.
    This preserves node identity, but the list still costs O(n) extra memory.
    Time: O(n). Extra space: O(n) for the list (plus O(h) recursive call stack).
*/


// class Solution {
//     List<TreeNode> ans = new ArrayList<>();

//     public void dfs(TreeNode node){

//         if(node== null) return;

//         ans.add(node);
//         dfs(node.left);
//         dfs(node.right);
//     }
//     public void flatten(TreeNode root) {

//         dfs(root);

//         for(int i =0; i <ans.size()-1 ; i++){
//             ans.get(i).left = null;
//             ans.get(i).right = ans.get(i+1);
//         }

//     }
// }






/*
    Intuition & notes - iterative in-place rewiring:
    At each node with a left subtree, move that subtree to the right because preorder visits it next.
    Find its rightmost node (the subtree's preorder tail) and attach the original right subtree there.
    Clear left, then continue along right. This changes pointers only, so no extra collection is needed.
    Time: O(n). Extra space: O(1).
*/



// class Solution {
//     public void flatten(TreeNode root) {

//         TreeNode curr = root;

//         while (curr != null) {

//             if (curr.left != null) {

//                 TreeNode r = curr.right;

//                 curr.right = curr.left;
//                 curr.left = null;

//                 TreeNode tempcurr = curr.right;

//                 while (tempcurr.right != null) {
//                     tempcurr = tempcurr.right;
//                 }

//                 tempcurr.right = r;
//             }

//             curr = curr.right;
//         }
//     }
// }







