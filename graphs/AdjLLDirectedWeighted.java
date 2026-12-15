/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

import java.util.LinkedList;

/**
 *
 * @author Muhammad Saleem
 */
public class AdjLLDirectedWeighted {
    int V;
    int E;
    int noV;
    LinkedList<Edge>adj[];

    public AdjLLDirectedWeighted(int V) {
        this.V = V;
        this.E = 0;
        this.noV = 0;
        adj = new LinkedList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }
                
    }
    
    public void addVertex(){
        if(V > noV)
            noV++;
        else
            System.out.println("cant add more");
    }
    public void addEdge(int u, int v, int w){
    
        Edge newEdge = new Edge(u, v, w);
        adj[u].offer(newEdge);
        E++;
    }
    public void display(){
    
        char ch='A';
        System.out.println("Vertices:   "+V);
        System.out.println("Edges:  "+E);
        for (int i = 0; i < V; i++) {
            System.out.print((ch++)+"-->");
            for (Edge e:adj[i]) {
                System.out.print(e.getV()+"|"+e.getW()+" |");
            }
            System.out.println("null");
        }
    }
    
}
