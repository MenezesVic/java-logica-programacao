package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class ExMatriz07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int m = scanner.nextInt(); // número de filas
        int n = scanner.nextInt(); // números de soldados por fila
        int[][] fila = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                fila[i][j] = scanner.nextInt();
            }
        }
        int numeroFila = scanner.nextInt();
        int indice = numeroFila - 1;
        int ultimo = fila[indice][n - 1]; // Guardar o valor do ultimo soldado
        
        for (int j = n - 1; j > 0; j--) {
            fila[indice][j] = fila[indice][j - 1]; // colocando os números pra direita
        }
        fila[indice][0] = ultimo;

        for (int[] linha : fila) {
            for (int soldado : linha) {
                System.out.print(soldado + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}