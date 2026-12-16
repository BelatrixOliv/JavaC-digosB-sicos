package ativ4;

import java.util.Scanner;

public class Ativ4 {

    static String triangulo(int lado1, int lado2, int lado3) {
     String tipo ="";

        if ((lado3 + lado2) > lado1 && (lado1 + lado2) > lado3 && (lado1 + lado3) > lado2) {
            if (lado1 == lado2 && lado3 == lado2 && lado1==lado3) {
                tipo = "e equilatero";
                
            } else if (lado1==lado2||lado3==lado2||lado1==lado3) {
                 tipo = "isoceles";

            } else  {
                 tipo = "escaleno";

            }

        } else {
            tipo = "Nao e triangulo";
        }
        
        return tipo;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int lado11,lado22,lado33;
        String tipo;
        
        System.out.println("digite os lados do triangulo");
        lado11 = teclado.nextInt();
        lado22 = teclado.nextInt();
        lado33 = teclado.nextInt();
        
        
        tipo = triangulo(lado11, lado22, lado33);
        System.out.println(tipo);
        
    }

}
