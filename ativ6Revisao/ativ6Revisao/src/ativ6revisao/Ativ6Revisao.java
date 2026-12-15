package ativ6revisao;

import java.util.Scanner;

public class Ativ6Revisao {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] numeros = new int[15][5];
        int[] repetidos = new int[75];

        int contador = 0;
        int contador2 = 0;

        for (int linha = 0; linha < 15; linha++) {
            for (int coluna = 0; coluna < 5; coluna++) {
                System.out.println("digite um numero");
                numeros[linha][coluna] = teclado.nextInt();

            }
        }

        for (int linha = 0; linha < 15; linha++) {
            for (int coluna = 0; coluna < 5; coluna++) {
                int verificador = 0;

                for (int i = 0; i < contador; i++) {
                    if (numeros[linha][coluna] == repetidos[i]) {
                        verificador = 1;
                    }
                }

                if (verificador != 1) {
                    for (int linha2 = 0; linha2 < 15; linha2++) {
                        for (int coluna2 = 0; coluna2 < 5; coluna2++) {

                            if (numeros[linha][coluna] == numeros[linha2][coluna2] && !(linha == linha2 && coluna == coluna2)&&verificador==0) {

                                repetidos[contador] = numeros[linha][coluna];
                                contador++;
                                verificador = 1;

                            }
                        }

                    }
                }

            }
        }

        for (int i = 0; i < contador; i++) {
            for (int linha = 0; linha < 15; linha++) {
                for (int coluna = 0; coluna < 5; coluna++) {
                    if (repetidos[i] == numeros[linha][coluna]) {
                        contador2++;
                    }
                }
            }
            contador2 = contador2 - 1;
            System.out.println("numero: " + repetidos[i] + " apareceu: " + contador2 + " vezes");
            contador2 = 0;
        }
    }

}
