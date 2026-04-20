package org.example;

public class Main {
    public static void main(String[] args) {
       //Pinta la letra L por pantalla hecha con asteriscos.

        int Altura = 6;
        int Base = 4;

        for (int i = 0; i < Altura; i++){
            System.out.println("*");
        }

        for (int i = 0; i < Base; i++){
            System.out.print("*");
        }
        System.out.println();
    }
}