package ativ3.primos;

import java.util.Scanner;

public class Ativ3Primos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numeroInformado[], numero, verificador = 2;
        numeroInformado = new int[9];

        for (int contador = 0; contador < 9; contador++) {
            System.out.println("digite um numero");
            numeroInformado[contador] = teclado.nextInt();

        }
        for (int contador = 0; contador < 9; contador++) {
            while (numeroInformado[contador]%verificador != 0) {
                verificador++;
                }
             if (numeroInformado[contador] == verificador || numeroInformado[contador] == 2) {
                    System.out.println(numeroInformado[contador]);
                    verificador = 2;
            }
        }
    }

}
