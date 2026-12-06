/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treess;

/**
 *
 * @author Muhammad Saleem
 */
public class BST {
    Node root;

    public BST() {
        this.root = null;
    }
    
    public int search(int key){
        return mySearch(root, key);
    }
    int count = 0;
    public int mySearch(Node root, int key){
        count++;
        if(root == null){
            System.out.println("Item not found");
        }else if(key < root.data){
            mySearch(root.left, key);
        }else if(key > root.data){
            mySearch(root.right, key);
        }else{
            System.out.println("Item found");
        }
        return count;
    }
    public void add(int key){
    
        root = myAdd(root, key);
    }
    public Node myAdd(Node root, int key){
        if(root == null){
            Node newNode = new Node(key);
            root = newNode;
        }else{
            if(key < root.data){
                root.left = myAdd(root.left, key);
            }else if(key > root.data){
                root.right = myAdd(root.right, key);
            }
        }
        
        return root;
    }
    
    public void preOrderTT(Node root){
    
        if(root == null)
            return;
        System.out.print(root.data+", ");
        preOrderTT(root.left);
        preOrderTT(root.right);
    }
    
    public void inOrderTT(Node root){
    
        if(root == null)
            return;
        
        inOrderTT(root.left);
        System.out.print(root.data+", ");
        inOrderTT(root.right);
    }
    
    public void postOrderTT(Node root){
    
        if(root == null)
            return;
        
        postOrderTT(root.left);
        postOrderTT(root.right);
        System.out.print(root.data+", ");
    }
    
}
