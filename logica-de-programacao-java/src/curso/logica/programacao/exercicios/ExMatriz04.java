package curso.logica.programacao.exercicios;

import java.util.Scanner;

// 4) Ler um inteiro N e uma matriz quadrada de ordem N. Mostrar a soma dos elementos acima da diagonal principal.
public class ExMatriz04 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[][] numeros = new int[n][n];
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros.length; j++) {
                numeros[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
           for (int j = 0; j < n; j++) {
                if (j > i) {
                    soma += numeros[i][j];
                }
           }
        }

        System.out.println(soma);
        scanner.close();
    }
}
