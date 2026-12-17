import java.util.*;

class Main {
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node inorderSuccessor(Node root, int key){
        Node succ=null;
        while(root!=null){
            if(key<root.data){
                succ=root;
                root=root.left;
            } else{
                root=root.right;
            }
        }
        return succ;
    }

    static Node inorderPredecessor(Node root, int key){
        Node pred=null;
        while(root!=null){
            if(key>root.data){
                pred=root;
                root=root.right;
            }
            else{
                root=root.left;
            }
        }
        return pred;
    }

    static Node insert(Node root, int val) {
        if (root == null) return new Node(val);

        if (val < root.data)
            root.left = insert(root.left, val);
        else if (val > root.data)
            root.right = insert(root.right, val);

        return root;
    }
    
    public static void main(String[] args) {
        int[] arr = {50, 30, 70, 20, 40, 60, 80};

        Node root = null;

        for (int x : arr) {
            root = insert(root, x);
        }

        int key = 50;

        Node s = inorderSuccessor(root, key);
        Node p = inorderPredecessor(root, key);

        System.out.println("Successor: " +
            (s == null ? "Not Found" : s.data));

        System.out.println("Predecessor: " +
            (p == null ? "Not Found" : p.data));
    }
}
