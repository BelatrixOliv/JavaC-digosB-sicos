package ativ6;

import java.util.Scanner;

public class Ativ6 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String vetorAutomoveis[], maisEconomico = "0", menosEconomico = "0";
        double vetorconsumo[],valorCombustivel;
        int numeroAutomoveis, contador = 0;


        System.out.println("digite quantos automoveis sao");
        numeroAutomoveis = teclado.nextInt();
        
        System.out.println("digite o valor do combustivel");
        valorCombustivel = teclado.nextDouble();

        vetorAutomoveis = new String[numeroAutomoveis];
        vetorconsumo = new double[numeroAutomoveis];

        for (int i = 0; i < numeroAutomoveis; i++) {
            System.out.println("digite o automovel");
            vetorAutomoveis[i] = teclado.next();

            System.out.println("agora o seu consumo medio de km/litro");
            vetorconsumo[i] = teclado.nextDouble();

        }
        int verificadorPreco;

        for (int i = 0; i < numeroAutomoveis; i++) {

            for (verificadorPreco = 0; verificadorPreco < numeroAutomoveis; verificadorPreco++) {
                if (vetorconsumo[i] >= vetorconsumo[verificadorPreco]) {
                    maisEconomico = vetorAutomoveis[i];
                    contador++;
                }

            }

            if (contador == numeroAutomoveis) {
                i = numeroAutomoveis;
            } else {
                verificadorPreco = 0;
                contador=0;
            }
        }

        System.out.println("mais economico: " + maisEconomico);
        contador=0;
        for (int i = 0; i < numeroAutomoveis; i++) {

            for (verificadorPreco = 0; verificadorPreco < numeroAutomoveis; verificadorPreco++) {
                if (vetorconsumo[i] <= vetorconsumo[verificadorPreco]) {
                    menosEconomico = vetorAutomoveis[i];
                    contador++;
                }

            }

            if (contador == numeroAutomoveis) {
                i = numeroAutomoveis;
            } else {
                verificadorPreco = 0;
                contador=0;
            }
        }
        System.out.println("menos economico: " + menosEconomico);
        
        double consumo780; 
        
        for (int i = 0; i < numeroAutomoveis; i++) {
         consumo780 = (780/vetorconsumo[i])*valorCombustivel;
            System.out.println("o veiculo "+vetorAutomoveis[i]+" gastara: "+consumo780+" para percorrer 780km");
        
        }
    }
}
