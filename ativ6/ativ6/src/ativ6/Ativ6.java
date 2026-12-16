package ativ6;

import java.util.Scanner;

public class Ativ6 {

    static double duracao(int hora1, int hora2, int minuto1, int minuto2) {

        double minutostotal=0;

        if (hora1 < hora2) {
            minutostotal = ((hora2*60)+minuto2)-((hora1*60)+minuto1);
            

        } else {
            minutostotal = (((hora2*60)+minuto2)-((hora1*60)+minuto1))+1440;
        }
        
        return minutostotal;

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int hora1, hora2, minuto1, minuto2;
        double minutostotal;

        System.out.println("digite a hora inicial e final");
        hora1 = teclado.nextInt();
        hora2 = teclado.nextInt();

        System.out.println("digite o minuto final e inicial");
        minuto1 = teclado.nextInt();
        minuto2 = teclado.nextInt();

        minutostotal = duracao(hora1, hora2, minuto1, minuto2);

        System.out.println("duracao do jogo em minutos: " + minutostotal);

    }

}
