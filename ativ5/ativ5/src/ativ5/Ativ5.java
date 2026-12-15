package ativ5;

import java.util.Scanner;

public class Ativ5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        String [] nomeLoja = new String[4];
        String [] nomeProdutos = new String[6];
        double [][] precos = new double [4][6];
        
        for (int i = 0; i < 4; i++) {
            System.out.println("digite o nome da loja");
            nomeLoja[i] = teclado.nextLine();
        }
        
        for (int i = 0; i < 6; i++) {
            System.out.println("digite o nome do produto");
            nomeProdutos[i] = teclado.nextLine();
        }
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.println("digite quanto esse produto: "+nomeProdutos[j]+" vale na loja: "+nomeLoja[i]);
                precos[i][j] = teclado.nextDouble();
            } 
        }
        
        //double verificador = 
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                if (precos[i][j]>50){
                    System.out.println(nomeLoja[i]+": "+nomeProdutos[j]);
                }
            }
        }
    }
    
}
