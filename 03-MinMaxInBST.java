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
    // find minimum element in BST
    static int findmin(Node root){
        if(root==null) return -1;
        while(root.left!=null){
            root=root.left;
        }
        return root.data;
    }
    // find maximum element in BST
    static int findmax(Node root){
        if(root==null) return -1;
        while(root.right!=null){
            root = root.right;
        }
        return root.data;
    }
    
    // Create BST from Array
    static Node createBST(int arr[]){
        Node root=null;
        for(int x:arr){
            root=insert(root,x);
        }
        return root;
    }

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
    public static void main(String[] args) {
        int[] arr = {50, 30, 70, 20, 40, 60, 80}; 
        Node root = createBST(arr);

        System.out.println(findmax(root));
        System.out.println(findmin(root));
    }
}
