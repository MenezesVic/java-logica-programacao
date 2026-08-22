package curso.logica.programacao.exercicios;

import java.util.Scanner;

/*
5) Fazer um programa para ler duas matrizes de números inteiros A e B, contendo de M linhas e N colunas cada. Depois,
gerar uma terceira matriz C onde cada elemento desta é a soma dos elementos correspondentes das matrizes originais.
Imprimir na tela a matriz gerada.
*/
public class ExMatriz05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int m = scanner.nextInt(); // Linhas
        int n = scanner.nextInt(); // Colunas
        int[][] matrizA = new int[m][n];
        int[][] matrizB = new int[m][n];
        int[][] matrizC = new int[m][n];

        // Ler Matriz A
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrizA[i][j] = scanner.nextInt();
            }
        }
        // Ler matriz B
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrizB[i][j] = scanner.nextInt();
            }
        }
        /*
         * 2 3
         * 3 5 2
         * 4 5 1
         * 2 4 5
         * 1 8 8
         */
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int soma = 0;
                if (i < m) {
                    soma += matrizA[i][j] + matrizB[i][j];
                    matrizC[i][j] = soma;
                }
            }
        }
        System.out.println();
        for (int[] linha : matrizC) {
            for (int valor : linha) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
