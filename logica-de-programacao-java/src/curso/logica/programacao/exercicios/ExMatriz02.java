package curso.logica.programacao.exercicios;
/*
2) Ler um número N e depois uma matriz quadrada NxN com números inteiros. Depois, mostrar na tela a soma dos
elementos de cada linha da matriz.
*/

import java.util.Scanner;

public class ExMatriz02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt(); // Ler um número e usar na linha e coluna da matriz
        int[][] numeros = new int[n][n]; // Matriz quadrada NxN
        int[] vetor = new int[n]; // Guardar a soma dos elementos de cada linha da matriz

        for (int i = 0; i < n; i++) { // Percorrer a linha da matriz
            for (int j = 0; j < n; j++) { // Percorrer a coluna da matriz
                numeros[i][j] = scanner.nextInt(); // Inserir os números na matriz
            }
        }

        for (int i = 0; i < n; i++) { // Percorrer a linha da matriz
            int soma = 0; // Inicializar soma = 0, porque nenhum número foi somado
            for (int j = 0; j < n; j++) { // Percorrer a coluna da matriz
                soma += numeros[i][j]; // Somar os números da matriz
            }
            vetor[i] = soma; // Guardar o resultado da soma de cada linha e cada coluna da matriz
        }

        for (int i = 0; i < n; i++) { // Percorrer o vetor
            System.out.println(vetor[i]); // Mostrar o resultado da soma guardada no vetor
        }
        scanner.close();
    }
}
