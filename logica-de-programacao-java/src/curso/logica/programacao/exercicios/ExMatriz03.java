package curso.logica.programacao.exercicios;

import java.util.Scanner;

/*
3) Ler um inteiro N e uma matriz quadrada de ordem N. Mostrar qual o maior elemento de cada linha. Suponha não haver
empates.
*/
public class ExMatriz03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[][] numeros = new int[n][n];
        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                numeros[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            int maior = 0;
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) {
                    maior = numeros[i][j];
                }
                if (numeros[i][j] > maior) {
                    maior = numeros[i][j];
                }
            }
            vetor[i] = maior;
        }

        for (int maiores : vetor) {
            System.out.println(maiores);
        }

        scanner.close();
    }
}
