package ativ2;

import java.util.Scanner;

public class Ativ2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double[][] numeros = new double[3][3];

        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.println("digite um numero");
                numeros[linha][coluna] = teclado.nextDouble();

            }
        }   for (int i = 0; i < 3; i++) {
            System.out.println(" ");
            for (int j = 0; j < 3; j++) {
                System.out.println(numeros[i][j]);
            }

        }

        
        double menor = numeros[0][0];

        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                if (numeros[linha][coluna]<menor){
                   menor = numeros[linha][coluna];
                    
                } 
            }
            
    }
        
 
        
        System.out.println("menor: "+menor);
        // System.out.println("menor: "+menorDefinitivo);
    }
}
