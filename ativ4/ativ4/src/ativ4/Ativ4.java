package ativ4;

import java.util.Scanner;

public class Ativ4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        String [] nomes = new String[6];
        double [][] notas = new double[6][3];
       
        
        for (int i = 0; i < 6; i++) {
            System.out.println("digite o nome do aluno");
            nomes[i] = teclado.nextLine();
        }
        
        for (int line = 0; line < 6; line++) {
            for (int colun = 0; colun < 3; colun++) {
                System.out.println("digite a nota");
                notas[line][colun] = teclado.nextDouble();
            }
        }
        
        double [] acumuladorNotas = new double[6];
        int contador = 0;
        
        for (int line = 0; line < 6; line++) {
            for (int colun = 0; colun < 3; colun++) {
                acumuladorNotas[line] = notas[line][colun] +  acumuladorNotas[line];
                
                
            }
        }
        
        for (int i = 0; i < 6; i++) {
            System.out.println(" ");
            acumuladorNotas[i] = acumuladorNotas[i]/3;
            
            System.out.println("aluno: "+nomes[i]+" media: "+acumuladorNotas[i]);
            if (acumuladorNotas[i]>=6){
                System.out.println("aluno: "+nomes[i]+" aprovado");
            } else {
                System.out.println("aluno: "+nomes[i]+" reprovado");
            }
        }
      
        
    }
    
}
