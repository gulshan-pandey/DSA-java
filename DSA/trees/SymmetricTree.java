package DSA.trees;

public class SymmetricTree {
    
}



/*
    Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

    

    Example 1:


    Input: root = [1,2,2,3,4,4,3]
    Output: true
    Example 2:


    Input: root = [1,2,2,null,3,null,3]
    Output: false
    
    Constraints:

    The number of nodes in the tree is in the range [1, 1000].
    -100 <= Node.val <= 100
    

    Follow up: Could you solve it both recursively and iteratively?



*/


// Recursive solution 

/*
INTUITION:
1. A binary tree is symmetric if its left and right subtrees
   are mirror images of each other.

2. Compare two nodes simultaneously:
   - Left subtree's LEFT  ↔ Right subtree's RIGHT
   - Left subtree's RIGHT ↔ Right subtree's LEFT

3. Base cases:
   - Both nodes NULL → true (mirror match).
   - Only one NULL → false (structural mismatch).
   - Values differ → false.

4. Recursively check both cross-pairs.
   If either pair is not symmetric, return false.

5. If all corresponding pairs match, return true.

NOTES:
- helper(root, root) works but checks every pair twice;
  helper(root.left, root.right) does half the work.
- Line `node1 == null & node2 == null` uses `&` (non-short-circuit);
  correct for booleans, but `&&` is the usual choice.
- Early return when res1 is false skips the second subtree check.
- Time: O(n), Space: O(h) recursion stack (O(n) if skewed).

*/


class Solution {
    public boolean isSymmetric(TreeNode root) {
        
       return helper(root, root);
    }


    public boolean helper(TreeNode node1, TreeNode node2){

        if(node1== null & node2==null) return true;

        if(node1 == null || node2== null) return false;

        if(node1.val != node2.val) return false;

        boolean res1 = helper(node1.left, node2.right);

        if(res1==false) return false;

        boolean res2 = helper(node1.right, node2.left);

        if(res2 ==false) return false;

        return true;

    }
}







// Iterative approach

/*
NOTES:
- Same mirror logic, but a queue of node PAIRS replaces the recursion stack.
- Push the cross-pairs (left.left, right.right) and (left.right, right.left).
- Both null -> continue (NOT return true; other pairs still need checking).
- Time: O(n), Space: O(n) for the queue.
- Needs: import java.util.Queue; import java.util.LinkedList;
*/


// class Solution {
//     public boolean isSymmetric(TreeNode root) {

//         if(root == null) return true;

//         Queue<TreeNode []>queue = new LinkedList<>();

//         queue.add( new TreeNode[]{root,root});

//         while(!queue.isEmpty()){
//             TreeNode [] pair = queue.poll();
//             TreeNode node1 =pair[0];
//             TreeNode node2 =pair[1];
//             if(node1 == null && node2 ==null) continue;
//             if(node1 == null || node2 ==null) return false;

//             if(node1.val != node2.val) return false;

//             queue.add(new TreeNode[]{node1.left,node2.right});
//             queue.add(new TreeNode[]{node1.right,node2.left});
//         }

//             return true;



//     }
// }



