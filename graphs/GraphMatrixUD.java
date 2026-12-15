/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

/**
 *
 * @author Muhammad Saleem
 */
public class GraphMatrixUD {
    int adj[][];
    int V;
    int E;
    int noV;

    public GraphMatrixUD(int V) {
        this.V = V;
        this.E = 0;
        this.noV = 0;
        adj = new int[V][V];
    }
    public void addVertex(){
    
        if(V > noV)
            noV++;
        else
            System.out.println("Cant add more vertices");
    }
    public void addEdge(int u, int v, int weight){
        adj[u][v] = weight;
        //adj[v][u] = 1;
        E++;
    }
    public void display(){
    
        System.out.println("Vertices:   "+V);
        System.out.println("Edges:  "+E);
        char ch ='A';
        System.out.println("  A B C D E");
        for (int i[]:adj) {
            System.out.print((ch++)+": ");
            for (int j:i) {
                System.out.print(j+" ");
            }
            System.out.println("");
        }
    }
    
    
}
