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
    // Search for an element in BST
    static boolean search(Node root, int key){
        if(root==null) return false;
        if(root.data==key) return true;
        if(key<root.data) return search(root.left,key);
        else return search(root.right,key);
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

        System.out.println(search(root, 40));
        System.out.println(search(root, 90));
    }
}
