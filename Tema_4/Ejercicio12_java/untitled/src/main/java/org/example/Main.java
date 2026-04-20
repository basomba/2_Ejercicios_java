package org.example;

public class Main {
    public static void main(String[] args) {
        //Imprime todos los múltiplos de 5 del 0 al 100 (con for)

        for(int i = 0; i < 100; i++){
         if (i % 5 == 0){
             System.out.println(i);
         }
        }
    }
}