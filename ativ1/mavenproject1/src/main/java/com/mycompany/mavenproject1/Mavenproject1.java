
package com.mycompany.mavenproject1;

import java.util.Scanner;

public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int numero[];
        numero = new int[5];
        
        
        for (int limite = 0;limite<5;limite++){
            System.out.println("digite um numero");
            numero[limite] = teclado.nextInt();
                 
            
        }
        
        for (int limite = 0;limite<5;limite++){
        
        if (numero[limite]%2==0){
                System.out.println(numero[limite]);
            numero[limite]++;
        }

        
    }
}
}
