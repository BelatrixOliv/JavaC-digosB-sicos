package ativ9;

import java.util.Scanner;

public class Ativ9 {

    static String abnt(String nome) {
        String[] nomeDividido = nome.split(" ");
        String primeiroNome = nomeDividido[0];
        int posicaoUltimo = nomeDividido.length - 1;
        String ultimoNome = nomeDividido[posicaoUltimo];
        String sobrenome="";

        for (int i = 0; i < nomeDividido.length - 1; i++) {
            if (nomeDividido[i].equals(primeiroNome)) {

            } else if (nomeDividido[i].equals(primeiroNome)){
            
            } else {
             sobrenome = sobrenome + " " + nomeDividido[i].charAt(0) +"."+" ";
            }
        }
        
        sobrenome = sobrenome.toUpperCase();
        return primeiroNome + sobrenome + ultimoNome;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome, nomeABNT;

        System.out.println("digite seu nome");
        nome = teclado.nextLine();

        System.out.println("Seu nome em ABNT:");

        nomeABNT = abnt(nome);

        System.out.println(nomeABNT);

    }

}
