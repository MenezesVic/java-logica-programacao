package curso.logica.programacao.exercicios;

import java.util.Scanner;

/*1) Ler dois números M e N, e depois ler uma matriz MxN de números inteiros, conforme exemplo. Em seguida, mostrar
na tela somente os números negativos da matriz.*/
public class ExMatriz01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int m = scanner.nextInt(); // Ler a quantidade de linha da matriz
        int n = scanner.nextInt(); // Ler a quantidade de coluna da matriz
        int[][] numeros = new int[m][n];

        for (int i = 0; i < m; i++) { // Percorrer a linha da matriz
            for (int j = 0; j < n; j++) { // Percorrer a coluna da matriz
                numeros[i][j] = scanner.nextInt(); // Inserir os números na matriz
            }
        }

        System.out.println("VALORES NEGATIVOS:");

        for (int i = 0; i < m; i++) { // Percorrer a linha da matriz
            for (int j = 0; j < n; j++) { // Percorrer a coluna da matriz
                if (numeros[i][j] < 0) { // Verificar se o número é negativo
                    System.out.println(numeros[i][j]); // Mostrar na tela o número negativo da matriz
                }
            }
        }

        scanner.close();
    }
}
