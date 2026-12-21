package DSA.trees;

public class ChildrenSumProperty {
    // Problem - https://www.naukri.com/code360/problems/childrensumproperty_790723

    /*
    Problem statement
        Given a binary tree of nodes 'N', you need to modify the value of its nodes, such that the tree holds the Children sum property.

        A binary tree is said to follow the children sum property if, for every node of that tree, the value of that node is equal to the sum of the value(s) of all of its children nodes( left child and the right child).

        Note :
        1. You can only increment the value of the nodes, in other words, the modified value must be at least equal to the original value of that node.
        2. You can not change the structure of the original binary tree.
        3. A binary tree is a tree in which each node has at most two children.      
        4. You can assume the value can be 0 for a NULL node and there can also be an empty tree.
        Detailed explanation ( Input/output format, Notes, Images )
        
        Time Limit : 1 sec


        Sample Input 1 :
        1
        2 35 10 2 3 5 2 -1 -1 -1 -1 -1 -1 -1 -1 
        Sample Output 1 :
        Valid ( One of the possible answers is : 45 35 10 32 3 8 2 -1 -1 -1 -1 -1, thus if the user modifies the given tree like this, the output printed will be valid).
        Explanation For Sample Input 1 :
        The tree can be represented as follows :

        The value at the root node is 2 which is less than the sum of its children’s values (35 + 10). So we simply increase the value at the root node to 45. The node with value  = 35 has children with values 2 and 3 so their sum i.s 2 + 3 = 5 < 35. As we can't decrement any value, so instead we have to increase the sum of children and thus we update 35's children (2 and 3) as 30 and 5 so that 30 + 5 = 35 and the same is done for the children of the node with value = 10.
        The final tree looks like this :

        Note that there can be many other valid solutions.


        Sample Input 2 :
        1
        10 5 5 -1 -1 -1 -1
        Sample Output 2 :
        Valid 

        Constraints :
            1 <= T <= 10^2
            0 <= N <= 10^2
            1 <= node.Value <= 10^6
        */
    }


/*
NOTES & INTUITION  (DFS: fix on the way DOWN, then fix on the way UP)
1. We can only INCREASE values. A parent can always be raised to its children's sum, but if the parent
   is bigger, the children must be raised first so the parent never has to go down.
2. Going down (preorder): sum = left + right.
   - parent <= sum -> parent = sum
   - parent > sum  -> set BOTH children = parent (pushing the bigger value down means no child sum is too small later)
3. Recurse into left and right.
4. Coming back up (postorder): parent = left + right (only if it is not a leaf). The children may have
   grown in the recursion, so this repairs the parent. It never decreases, because the children only grow.
5. Leaves keep their value. The null checks treat a missing child as 0.
Time: O(N)   Space: O(H) recursion stack
*/


//  class Solution {

    
//     public static void changeTree(BinaryTreeNode < Integer > root) {
//         // Write your code here.
//         if(root== null) return;
//            int sum = 0;
//         if(root.left != null) sum += root.left.data;
//         if(root.right != null) sum += root.right.data;

//         if(root.data<= sum) root.data = sum;
//         else{
//             if(root.left != null) root.left.data = root.data;
//              if(root.right != null) root.right.data = root.data;
//         }
//         changeTree(root.left);
//         changeTree(root.right);

//         int sumback = 0;
//          if(root.left != null) sumback += root.left.data;
//         if(root.right != null) sumback += root.right.data;
//         if(root.left!= null || root.right != null ) root.data = sumback;
        
        
        
//     }
// }