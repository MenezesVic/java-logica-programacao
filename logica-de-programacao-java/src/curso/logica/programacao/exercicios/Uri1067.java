package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1067 {
    public static void main(String[] args) {
        /* Leia um valor inteiro X (1 ≤ X ≤ 1000). Em seguida mostre os ímpares de 1 até X,
        um valor por linha, inclusive o X, se for o caso.
         */
        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();

        for (int i = 0; i <= x ; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}
