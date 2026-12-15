package ativ5;

import java.util.Scanner;

public class Ativ5 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double vetor100[];
        vetor100 = new double[100];
        double vetor5[];
        vetor5 = new double[5];
        int verificador = 0;

        for (int contador = 0; contador < 100; contador++) {
            int numeroAleatorio = (int) (Math.random() * 100);
            vetor100[contador] = numeroAleatorio;
            System.out.println(vetor100[contador]);

        }
        for (int contador = 0; contador < 5; contador++) {
            System.out.println("digite um numero qualquer");
            vetor5[contador] = teclado.nextDouble();

        }
        
        int contadorAuxiliar;
        
        for (int contador = 0; contador < 5; contador++) {
            

            for ( contadorAuxiliar = 0; contadorAuxiliar < 100; contadorAuxiliar++) {

                if (vetor5[contador] == vetor100[contadorAuxiliar]) {
                    System.out.println("numero: " + vetor5[contador] + " consta no vetor 100");
                    System.out.println("posicao: " + contadorAuxiliar);

                }
               
            }
            contadorAuxiliar=0;
        }
    }

}
