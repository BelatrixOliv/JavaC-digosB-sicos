package ativ4;

import java.util.Scanner;

public class Ativ4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String animal[];
        animal = new String[5];
        String fruta[];
        fruta = new String[5];
        String mesclador[];
        mesclador = new String[10];

        for (int contador = 0; contador < 5; contador++) {
            System.out.println("digite um animal");
            animal[contador] = teclado.next();

        }
        for (int contador = 0; contador < 5; contador++){
           System.out.println("digite uma fruta");
           fruta[contador] = teclado.next();
        }
        
        for (int contador = 0; contador<5;contador++){
            mesclador[contador] = animal[contador];
            System.out.println(mesclador[contador]+",");
            mesclador[contador] = fruta[contador];
            System.out.println(mesclador[contador]+",");
        }
    } 

}
