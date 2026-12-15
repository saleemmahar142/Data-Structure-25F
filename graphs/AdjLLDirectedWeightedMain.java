/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

/**
 *
 * @author Muhammad Saleem
 */
public class AdjLLDirectedWeightedMain {
    public static void main(String[] args) {
        AdjLLDirectedWeighted ll = new AdjLLDirectedWeighted(5);
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        ll.addVertex();
        
        ll.addEdge(0, 1, 5);
        ll.addEdge(1, 2, 2);
        ll.addEdge(1, 3, 8);
        ll.addEdge(3, 0, 7);
        ll.addEdge(2, 4, 4);
        ll.addEdge(4, 3, 10);
        
        ll.display();
    }
}
