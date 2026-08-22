package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1153 {
    public static void main(String[] args) {
        /* Ler um valor N. Calcular e escrever seu respectivo fatorial. 
        Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1. */
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int resultadoFatorial = 1;
        for (int i = 1; i <= n; i++) {
            resultadoFatorial *= i;
        }
        System.out.println(resultadoFatorial);
        scanner.close();
    }
}
