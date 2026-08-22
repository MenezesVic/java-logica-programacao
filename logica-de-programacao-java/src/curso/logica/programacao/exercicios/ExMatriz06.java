package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

/*
6) Ler uma matriz quadrada de ordem N, contendo números reais. Em seguida, fazer as seguintes ações:
a) calcular e imprimir a soma de todos os elementos positivos da matriz.
b) fazer a leitura do índice de uma linha da matriz e, daí, imprimir todos os elementos desta linha.
c) fazer a leitura do índice de uma coluna da matriz e, daí, imprimir todos os elementos desta coluna.
d) imprimir os elementos da diagonal principal da matriz.
e) alterar a matriz elevando ao quadrado todos os números negativos da mesma. Em seguida imprimir a matriz alterada
*/
public class ExMatriz06 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        double[][] matriz = new double[n][n];
        double somaPositivios = 0.0;

        // Ler uma matriz quadrada
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = scanner.nextDouble();
            }
        }
        int linha = scanner.nextInt(); // Ler a linha escolhida
        int coluna = scanner.nextInt(); // Ler a coluna escolhida

        // a) calcular e imprimir a soma de todos os elementos positivos da matriz.
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if (matriz[i][j] > 0) {
                    somaPositivios += matriz[i][j];
                }
            }
        }
        System.out.printf("SOMA DOS POSITIVOS: %.1f%n", somaPositivios);

        // b) fazer a leitura do índice de uma linha da matriz e, daí, imprimir todos os
        // elementos desta linha.
        System.out.print("LINHA ESCOLHIDA: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == linha) {
                    System.out.print(matriz[i][j] + " ");
                }
            }
        }
        System.out.println();
        // c) fazer a leitura do índice de uma coluna da matriz e, daí, imprimir todos
        // os elementos desta coluna.
        System.out.print("COLUNA ESCOLHIDA: ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if (j == coluna) {
                    System.out.print(matriz[i][j] + " ");
                }
            }
        }
        System.out.println();

        // d) imprimir os elementos da diagonal principal da matriz.
        System.out.print("DIAGONAL PRINCIPAL: ");
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(matriz[i][i] + " ");
        }
        System.out.println();

        // e) alterar a matriz elevando ao quadrado todos os números negativos da mesma.
        // Em seguida imprimir a matriz alterada
        System.out.println("MATRIZ ALTERADA:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if (matriz[i][j] < 0) {
                    matriz[i][j] = matriz[i][j] * matriz[i][j];
                }
            }
        }
        for (double[] linhaMatriz : matriz) {
            for (double valor : linhaMatriz) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
