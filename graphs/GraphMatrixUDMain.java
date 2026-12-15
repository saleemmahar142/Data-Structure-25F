/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

/**
 *
 * @author Muhammad Saleem
 */
public class GraphMatrixUDMain {
    public static void main(String[] args) {
        GraphMatrixUD ud = new GraphMatrixUD(5);
        ud.addVertex();
        ud.addVertex();
        ud.addVertex();
        ud.addVertex();
        ud.addVertex();
        ud.addVertex();
        ud.addEdge(0, 1, 2);
        ud.addEdge(3, 0, 4);
        ud.addEdge(1, 2, 6);
        ud.addEdge(1, 3, 8);
        ud.addEdge(2, 4, 8);
        ud.addEdge(4, 3, 6);
        ud.display();
    }
            
}
