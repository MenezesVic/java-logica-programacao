package curso.logica.programacao.exercicios;

import java.util.Scanner;

/*
2) Faça um programa que leia N números inteiros e armazene-os em um vetor. Em seguida, mostre na tela:
- todos os números pares
- a quantidade de números pares
*/
public class ExVetor02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Tamanho do vetor
        int n = scanner.nextInt();
        // declarar o vetor
        int[] numeros = new int[n];

        // Armazenar os números no vetor
        for (int i = 0; i < n; i++) {
            numeros[i] = scanner.nextInt();
        }

        // Contador de Números pares
        int qtdPares = 0;

        // Percorrer o vetor pra descobrir se o número é Par e a quantidade de pares
        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
                qtdPares++;
            }
        }

        System.out.println();
        System.out.println(qtdPares);

        scanner.close();
    }
}
