package ativ3;

import java.util.Scanner;

public class Ativ3 {

    static void convercao(double a) {
        double horas, minutos, segundos;

        horas = a / 3600;
        if (horas < 1) {
            horas = 0;
        }
        minutos = a / 60;
        if (minutos < 1) {
            minutos = 0;
        }
        segundos = a * 1;

        System.out.println("Tempo: horas: " + horas + " minutos" + minutos + " segundos: " + segundos);
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double segundos;
        System.out.println("informe o valor em segundos");
        segundos = teclado.nextDouble();

        convercao(segundos);
    }

}
