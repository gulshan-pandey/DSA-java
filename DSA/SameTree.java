package DSA;

public class SameTree {
    
}


/**
 * 
 * Given the roots of two binary trees p and q, write a function to check if they are the same or not.

    Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

    

    Example 1:


    Input: p = [1,2,3], q = [1,2,3]
    Output: true
    Example 2:


    Input: p = [1,2], q = [1,null,2]
    Output: false
    Example 3:


    Input: p = [1,2,1], q = [1,1,2]
    Output: false
 */


// --------soultion-----
//Every recursive call compares two corresponding nodes. If both are null, return true; if only one is null or their values differ, return false. Otherwise, recursively compare their left and right children. Finally, return true only if both subtree comparisons return true.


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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        
        if(p == null && q == null) return true;

        if(p ==null || q == null) return false;

        if(q.val != p.val) return false;

        boolean lans = isSameTree(p.left, q.left);
        boolean rans = isSameTree(p.right, q.right);

        return lans && rans;
    }
}




// by Level order traversing approach


// class Solution {
//     public boolean isSameTree(TreeNode p, TreeNode q) {

//         Queue<TreeNode[]> queue = new LinkedList<>();

//         queue.offer(new TreeNode[]{p, q});

//         while(!queue.isEmpty()) {

//             TreeNode[] pair = queue.poll();

//             TreeNode a = pair[0];
//             TreeNode b = pair[1];

//             if(a == null && b == null) continue;

//             if(a == null || b == null) return false;

//             if(a.val != b.val) return false;

//             queue.offer(new TreeNode[]{a.left, b.left});
//             queue.offer(new TreeNode[]{a.right, b.right});
//         }

//         return true;
//     }
// }