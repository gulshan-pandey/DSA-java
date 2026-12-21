package DSA.trees;

public class ConvertSortedArrayToBinarySearchTree {
    /*
    Given an integer array nums where the elements are sorted in ascending order, convert it to a height-balanced binary search tree.

    

    Example 1:


    Input: nums = [-10,-3,0,5,9]
    Output: [0,-3,9,-10,null,5]
    Explanation: [0,-10,5,null,-3,null,9] is also accepted:

    Example 2:


    Input: nums = [1,3]
    Output: [3,1]
    Explanation: [1,null,3] and [3,1] are both height-balanced BSTs.
    

    Constraints:

    1 <= nums.length <= 104
    -104 <= nums[i] <= 104
    nums is sorted in a strictly increasing order.
    */
}





/**
 * NOTES & INTUITION
 * - The array is sorted, so choosing the middle element makes it the root of a balanced BST.
 * - Values before the middle belong to the left subtree; values after it belong to the right subtree.
 * - `dfs(left, right)` builds a subtree from an inclusive array range.
 * - If `left > right`, the range is empty, so return null.
 * - Recursively choose each subrange's middle and attach the returned nodes as children.
 * - Every element is used once: O(n) time and O(log n) recursion space for a balanced tree.
 */
class Solution {

    public TreeNode dfs(int[] nums, int left, int right){
        if(left>right) return null;

        int mid = left +(right-left)/2;
        TreeNode node = new TreeNode(nums[mid]);
        node.left = dfs(nums,left,mid-1);
        node.right= dfs(nums,mid+1,right);

        return node;
    }
    public TreeNode sortedArrayToBST(int[] nums) {

        return dfs(nums,0,nums.length-1);
        
    }
}