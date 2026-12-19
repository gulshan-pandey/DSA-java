package DSA.trees;





import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class  SerializeAndDeserializeBinaryTree{

    /*
    Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

    Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

    Clarification: The input/output format is the same as how LeetCode serializes a binary tree. You do not necessarily need to follow this format, so please be creative and come up with different approaches yourself.

    

    Example 1:


    Input: root = [1,2,3,null,null,4,5]
    Output: [1,2,3,null,null,4,5]
    Example 2:

    Input: root = []
    Output: []
    

    Constraints:

    The number of nodes in the tree is in the range [0, 104].
    -1000 <= Node.val <= 1000
     */
}


/*
    Intuition & notes - level-order (BFS) serialization:
    BFS writes nodes in parent-before-child order, so deserialization can rebuild children in that same order.
    Include a null marker for missing children; without it, different tree shapes could produce the same values.
    While decoding, remove one parent at a time and consume its next two entries as left and right children.
    Time: O(n) for serialize and deserialize. Extra space: O(n) for the queue and encoded data.
*/


class Codec {

    public String serialize(TreeNode root) {

        if (root == null) return "";

        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);

        while (!queue.isEmpty()) {

            TreeNode node = queue.remove();

            if (node == null) {
                sb.append("null,");
                continue;
            }

            sb.append(node.val).append(",");

            queue.add(node.left);
            queue.add(node.right);
        }

        sb.deleteCharAt(sb.length() - 1);

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        if (data.isEmpty() || data.equals(" ")) return null;


        Queue<TreeNode> queue = new LinkedList<>();

        String[] arr = data.split(",");

        if (arr[0].equals("null")) return null;

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        queue.add(root);

        for(int i =1; i<arr.length; i++){

            TreeNode parent = queue.poll();

            if(!(arr[i].equals( "null"))){
                TreeNode left = new TreeNode(Integer.parseInt(arr[i]));
                parent.left = left;
                queue.add(left);
            }
            if(!(arr[++i].equals("null"))){
                TreeNode right = new TreeNode(Integer.parseInt(arr[i]));
                parent.right = right;
                queue.add(right);
            }

        }


        return root;
    }
}





/*
    Intuition & notes - preorder (DFS) serialization:
    Record root, then its left subtree, then its right subtree. Write # whenever a child is null.
    The null markers tell the decoder exactly where each subtree ends, so recursive decoding mirrors encoding.
    During deserialization, a shared index advances once per token; # returns null, otherwise build left then right.
    Time: O(n) for serialize and deserialize. Extra space: O(n) for encoded data and O(h) recursion stack.
*/


// class Codec {

//     // Encodes a tree to a single string.
//     public String serialize(TreeNode root) {

//         if (root == null) return "";

//         StringBuilder sb = new StringBuilder();

//         preorder(root, sb);

//         sb.deleteCharAt(sb.length() - 1);

//         return sb.toString();
//     }

//     // DFS Preorder: Root -> Left -> Right
//     private void preorder(TreeNode root, StringBuilder sb) {

//         if (root == null) {
//             sb.append("#,");
//             return;
//         }

//         sb.append(root.val).append(",");

//         preorder(root.left, sb);
//         preorder(root.right, sb);
//     }

//     // Decodes your encoded data to tree.
//     private int index;

//     public TreeNode deserialize(String data) {

//         if (data.isEmpty()) return null;

//         String[] arr = data.split(",");

//         index = 0;

//         return buildTree(arr);
//     }

//     private TreeNode buildTree(String[] arr) {

//         if (arr[index].equals("#")) {
//             index++;
//             return null;
//         }

//         TreeNode root = new TreeNode(Integer.parseInt(arr[index]));
//         index++;

//         root.left = buildTree(arr);
//         root.right = buildTree(arr);

//         return root;
//     }
// }

