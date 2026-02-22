package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    //Pide una hora y devuelve buenos días/tardes/noches.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese horario y devolveremos buenos días/tardes/noches ");

        int hs = scanner.nextInt();

        if (hs > 6 && hs <= 12){
            System.out.print("buenos dias");
        } else if (hs > 13 && hs <= 19) {
            System.out.print("buenas tardes ");
        } else if (hs > 20 && hs <= 24) {
            System.out.print("buneas noches ");
        }else {
            System.out.print("ingrese datos validos Error!!!");
        }

        scanner.close();

    }
}