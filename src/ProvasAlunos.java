package com.escola.entities;

import java.util.Scanner;

public class ProvasAlunos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos alunos deseja cadastrar? ");
        int n = sc.nextInt();
        sc.nextLine();


        Aluno[] alunos = new Aluno[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nDigite o nome do aluno " + (i + 1) + ": ");
            String nome = sc.nextLine();

            System.out.print("Quantas provas esse aluno fez? ");
            int qtdProvas = sc.nextInt();
            sc.nextLine(); // consumir \n


            alunos[i] = new Aluno(nome, qtdProvas);


            alunos[i].preencherNotas();
        }


        System.out.println("\n" + "=".repeat(40));
        System.out.println("RESULTADO FINAL");
        System.out.println("=".repeat(40));

        for (Aluno aluno : alunos) {
            aluno.exibirDados();
        }

        sc.close();
    }
}