import java.util.*;

class Node{
    int data;
    Node left,right;
    Node(int data){
        this.data=data;
        left=right=null;
    }
}
class Main {
    // Create BST from Array
    static Node createBST(int arr[]){
        Node root=null;
        for(int x:arr){
            root=insert(root,x);
        }
        return root;
    }
    // Insert element into BST
    static Node insert(Node root, int val){
        if(root==null){
            return new Node(val);
        }
        if(val<root.data){
            root.left=insert(root.left,val);
        } 
        else if(val>root.data){
            root.right=insert(root.right,val);
        }
        return root;
    }
    // Inorder Traversal
    static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    public static void main(String[] args) {
        int[] arr = {50, 30, 70, 20, 40, 60, 80};
        
        Node root = createBST(arr);

        System.out.println("Inorder Traversal:");
        inorder(root);
    }
}
