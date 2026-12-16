package ativ5;

import java.util.Scanner;

public class Ativ5 {

    static double mediaCalculo(double nota1, double nota2, double nota3, char letra) {
        double media = 0;

        if (letra == 'a' || letra == 'A') {
            media = (nota1 + nota2 + nota3) / 3.0;

        } else if (letra == 'p' || letra == 'P') {
            media = ((nota1 * 5) + (nota2 * 3) + (nota3 * 2)) / (5.0 + 3.0 + 2.0);
        }

        return media;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double nota1, nota2, nota3,media;
        char letra;

        System.out.println("digite as notas");
        nota1 = teclado.nextDouble();
        nota2 = teclado.nextDouble();
        nota3 = teclado.nextDouble();
        
         System.out.println("digite: A para media normal e P para ponderada");
         letra = teclado.next().charAt(0);
        
        media = mediaCalculo(nota1, nota2, nota3, letra);
        
        System.out.println(media);

    }

}
