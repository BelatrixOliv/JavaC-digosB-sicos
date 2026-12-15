package com.mycompany.ativ2;

import java.util.Scanner;

public class Ativ2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int limite=0;
        double numero[];
        numero = new double[10];
        
        while (limite<10) {
            System.out.println("digite um numero");
            numero[limite] = teclado.nextInt();
            limite++;
        }
        
        int cont=0;
        limite = 0;
        while (limite<10) {
            
            if (numero[limite]>50){
            System.out.println(numero[limite]);
            cont++;
            limite++;
            } else {
                limite++;
            }
        }
        
        if (cont==0){
            System.out.println("nao existe maior que 50");
        }
        
    }
}
