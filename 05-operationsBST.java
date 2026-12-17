import java.util.*;

class Main {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Height of BST (number of edges)
    static int height(Node root) {
        if (root == null) return -1;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    // Count total nodes
    static int countNodes(Node root) {
        if (root == null) return 0;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // Count leaf nodes
    static int countLeafNodes(Node root) {
        if (root == null) return 0;

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeafNodes(root.left) + countLeafNodes(root.right);
    }

    // Count internal nodes
    static int countInternalNodes(Node root) {
        if (root == null) return 0;

        if (root.left == null && root.right == null) {
            return 0;
        }

        return 1 + countInternalNodes(root.left)
                 + countInternalNodes(root.right);
    }

    // Insert into BST
    static Node insert(Node root, int val) {
        if (root == null) return new Node(val);

        if (val < root.data)
            root.left = insert(root.left, val);
        else if (val > root.data)
            root.right = insert(root.right, val);

        return root;
    }

    // Sum of all nodes
    static int sumNodes(Node root) {
        if (root == null) return 0;

        return root.data + sumNodes(root.left) + sumNodes(root.right);
    }

    // Count nodes in left subtree
    static int countLeftSubtree(Node root) {
        if (root == null) return 0;

        return countNodes(root.left);
    }

    // Count nodes in right subtree
    static int countRightSubtree(Node root) {
        if (root == null) return 0;

        return countNodes(root.right);
    }

    public static void main(String[] args) {

        int[] arr = {50, 30, 70, 20, 40, 60, 80};

        Node root = null;

        // Create BST
        for (int x : arr) {
            root = insert(root, x);
        }

        // Display results
        System.out.println("Height: " + height(root));

        System.out.println("Total Nodes: " + countNodes(root));

        System.out.println("Leaf Nodes: " + countLeafNodes(root));

        System.out.println("Internal Nodes: " + countInternalNodes(root));

        System.out.println("Sum of Nodes: " + sumNodes(root));

        System.out.println("Left Subtree Nodes: " + countLeftSubtree(root));

        System.out.println("Right Subtree Nodes: " + countRightSubtree(root));
    }
}
