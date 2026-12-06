/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursion;

/**
 *
 * @author Muhammad Saleem
 */
public class RecursioMain {
    
    static int display(int n){
        
        if(n==1)
            return 100;
        return display(n-1);
    }
    static int factorial(int n){
        if(n==1)
            return 2;
        return n* factorial(n-1);
    }
    
    static int fibo(int n){
    
        if(n==1 || n==2)
            return 1;
        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args) {
        //System.out.println(display(5));
        //System.out.println(factorial(5));
        System.out.println(fibo(3));
    }
}
