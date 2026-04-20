package org.example;


import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        //Ingrese un numero y  un caracter para piramide
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la altura ");
        int Altura = scanner.nextInt();

        System.out.print("Ingrese el caracter de relleno ");
        char Relleno = scanner.next().charAt(0);

        for(int i = 1; i <= Altura; i++){
            for (int k = 0; k < Altura - i;k++){
                System.out.print(" ");
            }
            for (int j = 0; j < (2*i - 1); j++){
                System.out.print(Relleno);
            }
            System.out.println();
            scanner.close();
        }
    }
}
