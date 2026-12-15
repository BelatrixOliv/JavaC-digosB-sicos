package ativ7;

import java.util.Scanner;

public class Ativ7 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcao;
        String decisao = "";
        String[] alunos = new String[40];
        String[] disciplina = new String[10];
        double[][] medias = new double[40][10];
        int contadorDisciplina = 0;
        int contadorAlunos = 0;
        int verificador = 0;
        int contadorMedias = 0;
        int contador = 0;

        while (decisao.equals("")) {
            contador = 0;

            System.out.println("             --MENU DE OPCOES--");
            System.out.println(
                    "1  Cadastrar um nome Disciplina\n"
                    + "2  Cadastrar um nome de Aluno \n"
                    + "3  Cadastrar uma Media de aluno em disciplina \n"
                    + "4  Listar disciplinas;\n"
                    + "5  Listar alunos;\n"
                    + "6  listar alunos e respectiva media em determinada disciplina;\n"
                    + "0  Sair");
            System.out.println(" ");
            System.out.println("O sistema aceita ate 40 alunos e 10 materias");
            opcao = teclado.nextInt();
            teclado.nextLine();
//-----------------------------------------------------------------------------------------
            if (opcao == 1) {
                for (int i = 0; i < 10; i++) {

                    if (verificador != 2) {
                        {
                            System.out.println("digite o nome da discipina");
                            disciplina[contadorDisciplina] = teclado.nextLine();
                            contadorDisciplina++;
                            System.out.println(".");
                            System.out.println(".");
                            System.out.println(".");
                            System.out.println(".");

                            System.out.println("deseja continuar? 1--sim 2--nao");
                            verificador = teclado.nextInt();
                            teclado.nextLine();
                        }
                    } else {
                        i = 10;
                        verificador = 0;
                    }
                }
//-----------------------------------------------------------------------------------------
            } else if (opcao == 2) {
                for (int i = 0; i < 40; i++) {

                    if (verificador != 2) {
                        {
                            System.out.println("digite o nome do aluno");
                            alunos[contadorAlunos] = teclado.nextLine();
                            contadorAlunos++;
                            System.out.println(".");
                            System.out.println(".");
                            System.out.println(".");
                            System.out.println(".");

                            System.out.println("deseja continuar? 1--sim 2--nao");
                            verificador = teclado.nextInt();
                            teclado.nextLine();
                        }
                    } else {
                        i = 40;
                        verificador = 0;
                    }
                }
//-----------------------------------------------------------------------------------------
            } else if (opcao == 3) {

                System.out.println("de qual aluno deseja cadastrar a media?");
                for (int i = 0; i < contadorAlunos; i++) {
                    System.out.println(alunos[i] + "--" + contador);
                    System.out.println(" ");
                    contador++;
                }
                int numeroDoaluno;
                System.out.println("digite o numero que corresponde ao aluno");
                numeroDoaluno = teclado.nextInt();
                contador = 0;

                System.out.println("em qual da materia que deseja cadastrar a media do aluno: " + alunos[numeroDoaluno]);
                for (int j = 0; j < contadorDisciplina; j++) {
                    System.out.println(disciplina[j] + "--" + contador);
                    System.out.println(" ");
                    contador++;
                }
                int materia;
                System.out.println("digite o numero que corresponde a materia");
                materia = teclado.nextInt();

                double media;
                System.out.println("agora digite a media");
                media = teclado.nextDouble();

                medias[numeroDoaluno][materia] = media;
//-----------------------------------------------------------------------------------------
            } else if (opcao == 4) {
                System.out.println("-----DISCIPLINA:-----");
                for (int i = 0; i < contadorDisciplina; i++) {
                    System.out.println(disciplina[i]);
                    System.out.println(" ");
                }

            } else if (opcao == 5) {
                System.out.println("-----ALUNOS:-----");
                for (int i = 0; i < contadorAlunos; i++) {
                    System.out.println(alunos[i]);
                    System.out.println(" ");
                }
            } else if (opcao == 6) {
                System.out.println("-----ALUNO E MEDIA:-----");

                for (int linha = 0; linha < contadorAlunos; linha++) {
                    for (int coluna = 0; coluna < contadorDisciplina; coluna++) {
                        
                     System.out.println("aluno: " + alunos[linha] + " media: " + medias[linha][coluna] + " em: " + disciplina[coluna]);

                            
                        
                    }
                }
            } else if (opcao == 0) {
                decisao = "sair";
            } else {
                System.out.println("Resposta invalida");
            }
        }

    }
}
