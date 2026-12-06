/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treess;

/**
 *
 * @author Muhammad Saleem
 */
public class BinaryTreeMain {
    public static void main(String[] args) {
        
        Node a1 = new Node(1);
        Node a2 = new Node(9);
        Node a3 = new Node(92);
        Node a4 = new Node(84);
        Node a5 = new Node(53);
        Node a6 = new Node(11);
        Node a7 = new Node(24);
        Node a8 = new Node(72);
        Node a9 = new Node(33);
        Node a10 = new Node(76);
        Node a11 = new Node(32);
        Node a12 = new Node(83);
        Node a13 = new Node(13);
        Node a14 = new Node(62);
        Node a15 = new Node(7);
        
        BinaryTree tree = new BinaryTree();
        tree.root = a1;
        tree.root.left = a2;
        tree.root.right = a3;
        tree.root.left.left = a4;
        tree.root.left.right = a5;
        tree.root.right.left = a6;
        tree.root.right.right = a7;
        tree.root.left.left.left = a8;
        tree.root.left.left.right = a9;
        tree.root.left.right.left = a10;
        tree.root.left.right.right = a11;
        tree.root.right.left.left = a12;
        tree.root.right.left.right = a13;
        tree.root.right.right.left = a14;
        tree.root.right.right.right = a15;
        
        System.out.println("");
        System.out.println("Pre Order TT");
        tree.preOrderTT(tree.root);
        
        System.out.println("");
        System.out.println("In Order TT");
        tree.inOrderTT(tree.root);
        
        System.out.println("");
        System.out.println("Post Order TT");
        tree.postOrderTT(tree.root);
    }
}
