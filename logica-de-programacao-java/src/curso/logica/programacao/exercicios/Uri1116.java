package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1116 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int qtdParesValores = scanner.nextInt();

        for (int i = 0; i < qtdParesValores; i++) {
            int dividendo = scanner.nextInt();
            int divisor = scanner.nextInt();

            if (divisor == 0) {
                System.out.println("divisao impossivel");
            } else {
                double resultado = (double) dividendo / divisor;
                System.out.printf("%.1f%n", resultado);
            }

        }
        scanner.close();
    }
}
