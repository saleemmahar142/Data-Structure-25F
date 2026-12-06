/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treess;

/**
 *
 * @author Muhammad Saleem
 */
public class BinaryTree {
    Node root;

    public BinaryTree() {
        this.root = null;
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
