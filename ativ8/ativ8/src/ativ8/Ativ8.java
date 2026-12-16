package ativ8;

import java.util.Scanner;
import javax.print.DocFlavor;

public class Ativ8 {

    static String maiorMenor(double numero1, double numero2, double numero3, double numero4, double numero5) {

        double[] numeros = new double[5];

        numeros[0] = numero1;
        numeros[1] = numero2;
        numeros[2] = numero3;
        numeros[3] = numero4;
        numeros[4] = numero5;

        double maior = numeros[0];
        double menor = numeros[0];

        for (int j = 0; j < 5; j++) {
            if (maior > numeros[j]) {

            } else {
                maior = numeros[j];

            }

        }

        for (int j = 0; j < 5; j++) {
            if (menor < numeros[j]) {

            } else {
                menor = numeros[j];

            }

        }

        String maiortexto = Double.toString(maior);
        String menortexto = Double.toString(menor);

        return (maiortexto + " "+menortexto);

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double numero1, numero2, numero3, numero4, numero5;
        
       String maiorMenor;

        System.out.println("digite 5 numeros");
        numero1 = teclado.nextDouble();
        numero2 = teclado.nextDouble();
        numero3 = teclado.nextDouble();
        numero4 = teclado.nextDouble();
        numero5 = teclado.nextDouble();

        maiorMenor = maiorMenor(numero1, numero2, numero3, numero4, numero5);

        System.out.println("maior numero e menor respectivamente :" + maiorMenor);

    }

}
