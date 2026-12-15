/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphs;

import java.util.LinkedList;
import javax.swing.JOptionPane;

/**
 *
 * @author Muhammad Saleem
 */
public class AdjLLUD {
    int V;
    int E;
    int noV;
    LinkedList<Integer> adj[];

    public AdjLLUD(int V) {
        this.V =V;
        this.E =0;
        this.noV =0;
        adj = new LinkedList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new LinkedList<>();
        }
        
        
    }
    
    public void addVertex(){
        if(V > noV)
            noV++;
        else
            JOptionPane.showMessageDialog(null,"cant add more vertex");
    }
    
    public void addEdge(int u, int v){
    
        adj[u].offer(v);
      //  adj[v].offer(u);
        E++;
    }
    public void display(){
        System.out.println("Vertices:   "+V);
        System.out.println("Edges:  "+E);
        char ch='A';
        for (int i = 0; i < V; i++) {
            System.out.print((ch++)+":");
            for (int j:adj[i]) {
                System.out.print(j+"-->");
            }
            System.out.println("null");
        }
    }
    
}
