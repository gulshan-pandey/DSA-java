package DSA.trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TwoSumIV {
    /*
    
    Given the root of a binary search tree and an integer k, return true if there exist two elements in the BST such that their sum is equal to k, or false otherwise.

    

    Example 1:


    Input: root = [5,3,6,2,4,null,7], k = 9
    Output: true
    Example 2:


    Input: root = [5,3,6,2,4,null,7], k = 28
    Output: false
    

    Constraints:

    The number of nodes in the tree is in the range [1, 104].
    -104 <= Node.val <= 104
    root is guaranteed to be a valid binary search tree.
    -105 <= k <= 105
    */
}




/* NOTES & INTUITION
 * Visit each node and check whether `k - node.val` was seen earlier. uses HashSet to store values already seen.
 * If yes, those two different nodes make the target; otherwise add this value to the set.
 * Checking before adding prevents using the same node twice.
 * Time O(n), extra space O(n).
 */

// class Solution {
//     Set<Integer> set = new HashSet<>();
//     boolean found = false;
//     public void dfs(TreeNode root, int k){
//         if( root == null )return;

//         if(set.contains(k-root.val)){
//             found = true;
//         }
//         set.add(root.val);
//         dfs(root.left, k);
//         dfs(root.right,k);
//     }
//     public boolean findTarget(TreeNode root, int k) {
//         dfs(root,k);
//         return found;        
//     }
// }





/* NOTES & INTUITION
 * Use a queue to visit nodes level by level and a set to remember values already seen.
 * For each node, check whether its complement `k - node.val` is in the set, then add its value.
 * Return true on a match; if the queue empties, no pair exists.
 * Time O(n), extra space O(n) for the queue and set.
 */

// class Solution {
//     Set<Integer> set = new HashSet<>();
    
//     public boolean findTarget(TreeNode root, int k) {
//         if (root == null) return false;
//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.add(root);

//         while(!queue.isEmpty()){
//             int size = queue.size();
//             for(int i =0; i<size; i++){
//                 TreeNode node = queue.remove();
//                 if(set.contains(k-node.val)){
//                     return true;
//                 }
//                 set.add(node.val);

//                 if(node.left != null){
//                     queue.add(node.left);
//                 }
//                 if(node.right != null){
//                     queue.add(node.right);
//                 }
//             }
//         }
//         return false;        
//     }
// }







// using 2 pointers of inorder traversal


/* NOTES & INTUITION
 * BST inorder traversal gives a sorted list, so use two pointers at the smallest and largest values.
 * If their sum is too small, move the left pointer up; if too large, move the right pointer down.
 * Stop when the pointers meet so one node cannot be used twice.
 * Time O(n), with O(n) list space (plus O(h) recursion space).
 */

class Solution {

    List <Integer> list = new ArrayList<>();

    public void dfs(TreeNode node){
        if(node == null) return;

        dfs(node.left);
        list.add(node.val);
        dfs(node.right);

    }
    public boolean findTarget(TreeNode root, int k) {
     dfs(root);   
     int i =0;
     int j =list.size()-1;
     while(i<j){
        if(list.get(i)+ list.get(j)>k){
            j--;
        }else if(list.get(i)+ list.get(j)<k){
            i++;
        }else return true;
     }  
     return false;  
    }
}













/* NOTES & INTUITION
 * Use two BST iterators: one moves from smallest to largest, the other from largest to smallest., by picking the refrence form binary search tree iterator.
 * The ascending iterator's stack starts with the root-to-leftmost path; the descending one stores the root-to-rightmost path.
 * `next()` pops the next value, then pushes the left path of its right subtree (ascending) or right path of its left subtree (descending).
 * Compare the two values: advance the smaller side when the sum is low, and the larger side when it is high.
 * Stop when the iterators meet or cross, so one node is never paired with itself.
 * Time O(n), extra space O(h) for the two stacks.
 */

// class Solution {
   
//     public boolean findTarget(TreeNode root, int k) {
//         BSTIterator  l = new BSTIterator(root,false);
//         BSTIterator  r = new BSTIterator(root,true);
//         int i = l.next();
//         int j = r.next();
//         while(i <j){
//             if(i + j ==k)return true;
//             else if(i + j> k){
//                 j = r.next();
//             }else if(i+ j < k ){
//                 i = l.next();
//             }
//         }
//         return false;

//     }
// }

// class BSTIterator{
//     Stack<TreeNode> stack = new Stack<>();
//     boolean rev;
//     public BSTIterator( TreeNode node, boolean rev){
//         this.rev = rev;
//         pushAll(node);
//     }
//     public void pushAll(TreeNode node){
//         while(node != null){
//             stack.push(node);
//             if(rev){
//                 node= node.right;
//             }else node = node.left;
//         }
//     }
//     public int next(){
//         TreeNode node = stack.pop();

//             if(rev){
//                 pushAll(node.left);
//             }else pushAll(node.right);
        
//             return node.val;
//     }

//     public boolean hasNext(){
//         return !stack.isEmpty();
//     }
    

// }












