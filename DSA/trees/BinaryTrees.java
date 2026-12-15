package DSA.trees;

import java.util.Scanner;

/*
NOTES & INTUITION (Binary Tree implementation - key concepts):
- Each Node has a value and left/right children; the tree only keeps a `root`.
- Almost every tree operation is recursive: do work on the node, recurse on
  left and right, base case node == null.
- Public method (no args) -> private/overloaded helper that takes the Node,
  a common pattern so callers never deal with Node directly.
- Unlike a BST, there is no ordering rule; the user decides the shape.
- Most operations: Time O(n), Space O(h) recursion stack (h = height, O(n) if skewed).
*/
public class BinaryTrees {

    public BinaryTrees() {

    }

    private static class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    // insert elements for root
    /*
    NOTES & INTUITION (interactive populate with Scanner):
    - Create the root, then recursively ask for each node: "left?" -> if true, read
      value, create node.left and recurse into it; same for right.
    - Builds the tree in preorder fashion (node, then its whole left subtree, then right).
    - Input is read with nextBoolean(), so answer "true"/"false".
    - Time: O(n) nodes entered, Space: O(h) recursion.
    */
    public void populate(Scanner scanner) {
        System.out.println("Enter the root node: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(scanner, root);
    }

    private void populate(Scanner scanner, Node node) {
        System.out.println("Do you want to enter left of " + node.value);
        boolean left = scanner.nextBoolean();
        if (left) {
            System.out.println("Enter the value of the left of " + node.value);
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(scanner, node.left);
        }

        System.out.println("Do you want to enter right of " + node.value);
        boolean right = scanner.nextBoolean();
        if (right) {
            System.out.println("Enter the value of the right of " + node.value);
            int value = scanner.nextInt();
            node.right = new Node(value);
            populate(scanner, node.right);
        }

    }

    /*
    NOTES & INTUITION (simple display with indentation):
    - Preorder print: node first, then children with one extra tab of indent,
      so depth is visible by indentation.
    - Time: O(n), Space: O(h).
    */
    public void display() {
        display(root, "");
    }

    public void display(Node node, String indent) {
        if (node == null) {
            return;
        }
        System.out.println(indent + node.value);
        display(node.left, indent + "\t");
        display(node.right, indent + "\t");
    }

    /*
    NOTES & INTUITION (pretty display = tree rotated 90 degrees left):
    - Reverse inorder (right, node, left): the right subtree prints on top, the
      left subtree below, so turning your head left shows the tree shape.
    - `level` controls how many "|" columns are printed before the "|---------->" arrow;
      root (level 0) prints its value alone.
    - Time: O(n), Space: O(h).
    */
    public void preetyDisplay() {
        preetyDisplay(root, 0);
    }

    private void preetyDisplay(Node node, int level) {

        if (node == null) {
            return;
        }

        preetyDisplay(node.right, level + 1);

        if (level != 0) {
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }
            System.out.println("|---------->" + node.value);
        } else {
            System.out.println(node.value);
        }
        preetyDisplay(node.left, level + 1);
    }


    // Traversals

    //PreOrder 
    /*
    NOTES & INTUITION (PreOrder: Node -> Left -> Right):
    - Process the node before its children. Uses: copy/serialize a tree,
      prefix expression.
    - println prints each value on its own line (the " " is just extra).
    - Time: O(n), Space: O(h).
    */
    public void preOrder(){
        preOrder(root);
    }
    public void preOrder(Node node){
        if(node==null){
            return;
        }

        System.out.println(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }


     //InOrder 
    /*
    NOTES & INTUITION (InOrder: Left -> Node -> Right):
    - Process left subtree, then node, then right. On a BST this gives sorted order.
    - Caveat (bug, not fixed): inOrder() calls preOrder(root), and inOrder(Node)
      recurses with preOrder(...) on children, so the output is NOT a real inorder.
      Should call inOrder(root) / inOrder(node.left) / inOrder(node.right).
    - Time: O(n), Space: O(h).
    */
     public void inOrder(){
        preOrder(root);
    }
    public void inOrder(Node node){
        if(node==null){
            return;
        }

        preOrder(node.left);
        System.out.println(node.value + " ");
        preOrder(node.right);
    }



     //PostOrder 
    /*
    NOTES & INTUITION (PostOrder: Left -> Right -> Node):
    - Children first, node last. Uses: deleting a tree, computing height/size,
      postfix expression evaluation (bottom-up work).
    - Caveat (bug, not fixed): postOrder() calls preOrder(root), and postOrder(Node)
      recurses with preOrder(...) on children -> output is NOT a real postorder.
    - Time: O(n), Space: O(h).
    */
     public void postOrder(){
        preOrder(root);
    }
    public void postOrder(Node node){
        if(node==null){
            return;
        }

        preOrder(node.left);
        preOrder(node.right);
        System.out.println(node.value + " ");
    }



    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BinaryTrees tree = new BinaryTrees();
        tree.populate(scanner);
        tree.preetyDisplay();

    }

}
