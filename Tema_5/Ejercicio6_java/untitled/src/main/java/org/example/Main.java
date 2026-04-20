package org.example;

public class Main{
    public static void main(String[]args){
        int n = 10;
        int a = 0;
        int b = 1;
        System.out.println("La secuencia Fibonacci " + n + "es");

        for (int i =1; i<=n;i++){
            System.out.println(a + " ");
            int siguiente = a+b;
            a = b;
            b = siguiente;
        }
    }
}