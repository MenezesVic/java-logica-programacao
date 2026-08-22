package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1157 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ler um número inteiro
        int n = scanner.nextInt();

        // Calcular todos os seus divisores
        for (int i = 1; i <= n ; i++) {
            if (n % i == 0) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}
