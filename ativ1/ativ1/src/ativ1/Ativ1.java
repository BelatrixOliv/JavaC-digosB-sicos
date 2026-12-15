package ativ1;

import java.util.Scanner;

public class Ativ1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double [][] numeros = new double[5][5];
        
        int auxiliar = 0;
        
        for (int linha = 0; linha < 5; linha++) {
            System.out.println(" ");
            for (int coluna = 0; coluna < 5; coluna++) {
                System.out.println("digite um numero");
                numeros[linha][coluna] = teclado.nextDouble();
            }
             
           
        }
        
        for (int linha = 0; linha < 5; linha++) {
            System.out.println(" ");
                for (int coluna = 0; coluna < 5; coluna++) {
                    System.out.println(numeros[linha][coluna]);
                    
                }
        }
    }
    
}
