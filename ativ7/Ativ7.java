package ativ7;

import java.util.Scanner;

public class Ativ7 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] nomeFuncionarios = new String[5];
        String[] comAumento = new String[5];
        double[] salarios = new double[5];
        int[] temposerviço = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("digite o nome do funcionario");
            nomeFuncionarios[i] = teclado.nextLine();

            System.out.println("digite o salario desse funcionario");
            salarios[i] = teclado.nextDouble();

            System.out.println("digite quantos anos esse funcionario está na empresa");
            temposerviço[i] = teclado.nextInt();

            teclado.nextLine();
        }

        double aumento = 0;
        
        System.out.println("FUNCIONARIOS SEM AUMENTO:");
        
        for (int i = 0; i < 5; i++) {
            if (salarios[i] < 1940 && temposerviço[i] > 5) {

            } else if (temposerviço[i] > 5) {

            } else if (salarios[i] < 1940) {

            } else {
                System.out.println("funcionario: " + nomeFuncionarios[i] + " sem aumento");
            }

           
        }
        
         System.out.println("FUNCIONARIOS COM AUMENTO:");
        for (int i = 0; i < 5; i++) {
            if (salarios[i] < 1940 && temposerviço[i] > 5) {
                aumento = ((salarios[i] * 35) / 100.0) + salarios[i];
                System.out.println("funcionario: " + nomeFuncionarios[i] + " aumento: " + aumento);

            } else if (temposerviço[i] > 5) {
                aumento = ((salarios[i] * 25) / 100.0) + salarios[i];
                System.out.println("funcionario: " + nomeFuncionarios[i] + " aumento: " + aumento);

            } else if (salarios[i] < 1940) {
                aumento = ((salarios[i] * 15) / 100.0) + salarios[i];
                System.out.println("funcionario: " + nomeFuncionarios[i] + " aumento: " + aumento);

            }
        }

    }

}
