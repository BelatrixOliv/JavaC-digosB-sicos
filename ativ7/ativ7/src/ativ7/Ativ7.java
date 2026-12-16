package ativ7;

import java.util.Scanner;

public class Ativ7 {

    static boolean verificarSeEprimo(int numero) {
        boolean confirmador;
        int verificador=2;

        while (numero % verificador != 0) {            
            verificador++;
        }

        if (verificador == numero) {
            confirmador = true;
        } else {
            confirmador = false;
        }

        return confirmador;

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        boolean confirmador;
        int numero;

        System.out.println("digite um numero");
        numero = teclado.nextInt();

        confirmador = verificarSeEprimo(numero);

        if (confirmador) {
            System.out.println("e primo");
        } else {
            System.out.println("nao e primo");
        }

    }

}
