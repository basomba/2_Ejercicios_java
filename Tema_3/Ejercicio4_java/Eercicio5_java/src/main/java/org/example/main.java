package org.example;

import java.util.Scanner;

public class main{
      public static void main(String[]args){
          //Recibe la altura y base de un triángulo y calcula su área.
          Scanner scanner = new Scanner(System.in);
          System.out.print("Ingrese la base del triangulo ");
          int base = scanner.nextInt();
          System.out.print("ingrese la altura del triangulo ");
          int altura = scanner.nextInt();
          int area = base * altura / 2;

          System.out.print("Elarea del triangulo es: " + area);
          scanner.close();
      }
}