/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treess;

import java.util.Scanner;

/**
 *
 * @author Muhammad Saleem
 */
public class BSTMain {
    public static void main(String[] args) {
        BST bst = new BST();
        bst.add(24);
        bst.add(10);
        bst.add(6);
        bst.add(7);
        bst.add(77);
        bst.add(12);
        bst.add(56);
        bst.add(23);
        bst.add(5);
        bst.add(8);
        bst.add(80);
        bst.add(90);
        bst.add(11);
        bst.add(15);
        
        
        
        System.out.println("");
        System.out.println("Pre Order TT");
        bst.preOrderTT(bst.root);
        
        System.out.println("");
        System.out.println("In Order TT");
        bst.inOrderTT(bst.root);
        
        System.out.println("");
        System.out.println("Post Order TT");
        bst.postOrderTT(bst.root);
        
        
        
        BST bst2 = new BST();
        bst2.add(1);
        bst2.add(2);
        bst2.add(3);
        bst2.add(4);
        bst2.add(5);
        bst2.add(6);
        bst2.add(7);
        bst2.add(8);
        bst2.add(9);
        bst2.add(10);
        
        System.out.println("");
        System.out.println("Pre Order TT");
        bst.preOrderTT(bst2.root);
        
        
        System.out.println("");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any key to find");
        int key = sc.nextInt();
        System.out.println("Time Complexity is: "+bst2.search(key));
        
    }
}
