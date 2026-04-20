package org.example;

public class Main{
    public static void main(String[]args){
        // crear letra u con *

        int heigth = 7;
        int widgth = 7;

        for (int i = 0; i < heigth; i++){
            for (int j = 0; j < widgth; j++){
                 if(j == 0 || j == widgth - 1 || i == heigth - 1){
                    System.out.print("*");
                 }else {
                     System.out.println(" ");
                 }
            }
        }
    }
}
