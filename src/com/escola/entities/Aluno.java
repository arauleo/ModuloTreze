package com.escola.entities;

import java.util.Scanner;

public class Aluno {

    private String nome;
    private double[] notas;


    public Aluno(String nome, int quantidadeProvas) {
        this.nome = nome;
        this.notas = new double[quantidadeProvas];
    }

    public void preencherNotas() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nPreenchendo notas do aluno: " + nome);

        for (int i = 0; i < notas.length; i++) {
            double nota;
            do {
                System.out.print("Digite a nota da prova " + (i + 1) + " (0 a 10): ");
                nota = sc.nextDouble();

                if (nota < 0 || nota > 10) {
                    System.out.println("❌ Nota inválida! A nota deve estar entre 0 e 10. Tente novamente.");
                }
            } while (nota < 0 || nota > 10);

            notas[i] = nota;
        }
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    public void exibirDados() {
        System.out.println("\n=== Aluno: " + nome + " ===");
        System.out.print("Notas: ");
        for (double nota : notas) {
            System.out.printf("%.2f  ", nota);
        }
        System.out.printf("\nMédia: %.1f\n", calcularMedia());
    }

    public String getNome() {
        return nome;
    }
}