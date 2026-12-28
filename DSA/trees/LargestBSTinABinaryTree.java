package DSA.trees;


public class LargestBSTinABinaryTree {
    
    // problem https://www.naukri.com/code360/problems/largest-bst-subtree_893103?leftPanelTabValue=PROBLEM&customSource=studio_nav
        
    
    /*
        Problem statement
        You have been given a Binary Tree of 'N' nodes, where the nodes have integer values. Your task is to return the size of the largest subtree of the binary tree which is also a BST.



        A binary search tree (BST) is a binary tree data structure which has the following properties.

        • The left subtree of a node contains only nodes with data less than the node’s data.
        • The right subtree of a node contains only nodes with data greater than the node’s data.
        • Both the left and right subtrees must also be binary search trees.


        Example:
        Given binary tree:

        In the given binary tree, subtree rooted at 2 is a BST and its size is 3.
        Detailed explanation ( Input/output format, Notes, Images )
        Sample Input 1 :
        2 1 3 -1 -1 -1 -1
        Sample Output 1:
        3
        Explanation for Sample 1:
        In the given binary tree, subtree rooted at 2 is a BST and its size is 3.

        Sample Input 2 :
        50 -1 20 -1 30 -1 40 -1 50 -1 -1
        Sample Output 2:
        4

        Constraints :
        1 <= 'N' <= 10^5
        0 <= 'data' <= 10^5     

        where 'N' is the number of nodes and 'data' denotes the node value of the binary tree nodes.

        Time limit: 1 sec
        */
}



 class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;
     TreeNode() {
         this.data = 0;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data) {
         this.data = data;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data, TreeNode left, TreeNode right) {
         this.data = data;
         this.left = left;
         this.right = right;
     }
 };






/* NOTES & INTUITION
 * Try every node as the root of a possible BST subtree.
 * For each one, validate the whole subtree using min/max limits from its ancestors.
 * If valid, count its nodes and update the largest size; then repeat for both children.
 * This is easy to follow, but validation and size counting revisit nodes many times.
 * Worst-case time is O(n^2); recursion space is O(h).
 */

// class Solution {
//      static int maxSize =0;
    
//     public static boolean isValidBST(TreeNode node, long min, long max){
//         if(node == null) return true;
//         if(node.data<=min || node.data>=max) {
//             return false;
//         }
        
//         return isValidBST(node.left,min, node.data) && 
//                 isValidBST(node.right, node.data,max);
        
//     }
    
//    public static int size(TreeNode  node) {
//     if (node == null) return 0;

//     return 1 + size(node.left) + size(node.right);
// }
    
//     public static void dfs(TreeNode node){
//         if (node== null) return;
//         if(isValidBST(node,Long.MIN_VALUE, Long.MAX_VALUE)){
//             maxSize = Math.max(maxSize, size(node));
//         }
        
//         dfs(node.left);
//         dfs(node.right);
//     }
//     public static int largestBST(TreeNode root) {
//         // Write your code here.
//                 dfs(root);
//         return maxSize;

//     }
// }









/* NOTES & INTUITION
 * Solve bottom-up: each subtree returns its minimum, maximum, BST status, and size wrapped in a Info object.
 * An empty subtree is a valid BST with size 0, min = +infinity, and max = -infinity.
 * Current is a BST only if both children are BSTs and left.max < current < right.min.
 * If valid, combine child sizes plus one; otherwise its size cannot form a BST with its parent.
 * Update the largest size whenever a valid subtree is found.
 * Each node is processed once: O(n) time and O(h) recursion space.
 * Reset `maxSize` before each top-level call if the same class instance is reused.
 */


class Info{
    int max;
    int min;
    boolean isBst;
    int size;

    public Info(int max, int min, boolean isBst, int size){
        this.max = max;
        this.min = min;
        this.isBst = isBst;
        this.size = size;
    }
    public Info(){};
}

class Solution {

    static int maxSize =0;
    public static  Info solve(TreeNode root){

        if(root == null) {
            return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, true,0);
        }

        Info left = solve(root.left);
        Info right = solve(root.right);

        Info currNode = new Info();
        currNode.size = left.size + right.size+1;
        currNode.max = Math.max(root.data, right.max);
        currNode.min = Math.min(root.data, left.min);

        if(left.isBst && right.isBst && (root.data> left.max && root.data< right.min)){
            currNode.isBst = true;
        }else {
            currNode.isBst = false;
        }

        if(currNode.isBst){
            maxSize = Math.max(maxSize,currNode.size);
        }

        return currNode;


    }

    
  
    
    
    public static int largestBST(TreeNode root) {
        Info temp = solve(root);
        return maxSize;

    }

}
