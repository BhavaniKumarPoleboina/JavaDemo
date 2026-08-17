package com.dsa;

public class BinarySearchTree {

    TreeNode root;

    public class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Method to create a sample binary tree
    public void createBinaryTree() {
        TreeNode f = new TreeNode(10);
        TreeNode s = new TreeNode(9);
        TreeNode th = new TreeNode(8);
        TreeNode fo = new TreeNode(7);
        TreeNode fi = new TreeNode(6);

        root = f;
        f.left = s;
        f.right = th;
        s.left = fo;
        s.right = fi;
    }

    // Pre-order Traversal (Root, Left, Right)
    void preOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " --> ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // Post-order Traversal (Left, Right, Root)
    void postOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " --> ");
    }

    // In-order Traversal (Left, Root, Right)
    void inOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " --> ");
        inOrder(root.right);
    }

    // Method to insert a value into the binary tree
    TreeNode insert(TreeNode root, int value) {
        if (root == null) {
            root = new TreeNode(value);
            return root;
        }
        if (value > root.data) {
            root.right = insert(root.right, value);
        } else {
            root.left = insert(root.left, value);
        }
        return root;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        // Create a binary tree
        bst.createBinaryTree();

        // Display tree traversals
        System.out.print("PreOrder: ");
        bst.preOrder(bst.root);
        System.out.println("null");

        System.out.print("PostOrder: ");
        bst.postOrder(bst.root);
        System.out.println("null");

        System.out.print("InOrder: ");
        bst.inOrder(bst.root);
        System.out.println("null");

        // Insert a new value and reprint traversals
        System.out.println("\nAfter inserting 11:");
        bst.root = bst.insert(bst.root, 11);

        System.out.print("PreOrder: ");
        bst.preOrder(bst.root);
        System.out.println("null");

        System.out.print("PostOrder: ");
        bst.postOrder(bst.root);
        System.out.println("null");

        System.out.print("InOrder: ");
        bst.inOrder(bst.root);
        System.out.println("null");
    }
}
