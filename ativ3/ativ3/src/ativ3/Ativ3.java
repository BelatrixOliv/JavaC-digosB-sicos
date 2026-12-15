package ativ3;

import java.util.Scanner;

public class Ativ3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double[][] numeroUsuario = new double[2][2];
        double[][] multiplicacao = new double[2][2];

        for (int linha = 0; linha < 2; linha++) {
            for (int coluna = 0; coluna < 2; coluna++) {
                System.out.println("digite um numero");
                numeroUsuario[linha][coluna] = teclado.nextDouble();
            }
        }

        double maior = numeroUsuario[0][0];

        // coluna = 7 maior = 9
        for (int linha = 0; linha < 2; linha++) {
            for (int coluna = 0; coluna < 2; coluna++) {
                if (numeroUsuario[linha][coluna] > maior) {
                    maior = numeroUsuario[linha][coluna];
                }
            }
        }

        for (int linha = 0; linha < 2; linha++) {
            System.out.println(" ");
            for (int coluna = 0; coluna < 2; coluna++) {
                multiplicacao[linha][coluna] = numeroUsuario[linha][coluna]*maior;
                System.out.println( multiplicacao[linha][coluna]);
            }
        }
    }

}
