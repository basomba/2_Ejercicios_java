package org.example;

import java.util.Scanner;

public class Main{
   public static void main(String[]args) {

       Scanner scanner = new Scanner(System.in);

       System.out.println("Ingresa un numero entero ");
       int num = scanner.nextInt();

       int ultnum = Math.abs(num)%10;

       System.out.println("El el ultimo numero del numero que se ingreso es "  + ultnum);

       scanner.close();
   }
}