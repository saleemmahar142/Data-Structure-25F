/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

/**
 *
 * @author Muhammad Saleem
 */
public class AdjLLUDMain {
    public static void main(String[] args) {
        AdjLLUD ll = new AdjLLUD(5);
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        
        ll.addEdge(0, 1);
        ll.addEdge(0, 3);
        ll.addEdge(2, 1);
        ll.addEdge(3, 1);
        ll.addEdge(2, 4);
        ll.addEdge(3, 4);
        
        ll.display();
    }
}
