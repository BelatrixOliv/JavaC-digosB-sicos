package ativ2;

import java.util.Scanner;

public class Ativ2 {

    static int soma(int a, int b) {
        int resposta, acum=0,maior, menor;
        
        if (a<b){
            maior = b;
            menor = a;
        } else {
            maior = a;
            menor = b;
        }
        
        for (int i = menor+1; i < maior; i++) {
            acum +=i;
        }
        
        resposta = acum;
        return resposta;

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int valor1, valor2, resposta;

        System.out.println("digite dois numero");
        valor1 = teclado.nextInt();
        valor2 = teclado.nextInt();

        resposta = soma(valor1, valor2);

        System.out.println("a soma entre seus numeros é: " + resposta);
    }

}
