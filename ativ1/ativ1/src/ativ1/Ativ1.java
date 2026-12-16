
package ativ1;

import java.util.Scanner;

public class Ativ1 {

     static double mult(double a, double b) {
        double resp;
        resp = a * b;
        return resp;

    }
    public static void main(String[] args) {
      
      Scanner teclado = new Scanner(System.in);
        double num1, num2,resposta;
        System.out.println("digite um numero");
        num1 = teclado.nextDouble();

        System.out.println("digite um numero");
        num2 = teclado.nextDouble();
        
        resposta = mult(num1,num2);
        
        System.out.println(resposta);
    }
}

