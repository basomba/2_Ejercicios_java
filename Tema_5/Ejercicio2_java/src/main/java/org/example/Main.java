package org.example;

public class Main{
    public static void main(String[]args){
        //Imprime los números de 320 a 160 de 20 en 20 (con do while)
        int i = 320;

        do {
            System.out.println(i + " ");
            i=i-20;
        }while (i > 160);
    }
}