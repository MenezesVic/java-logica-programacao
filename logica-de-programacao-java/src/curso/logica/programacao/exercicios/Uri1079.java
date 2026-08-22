package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1079 {
    public static void main(String[] args) {

        /* Leia 1 valor inteiro N, que representa o número de casos de teste que vem a seguir.
        Cada caso de teste consiste em 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada
        para cada um destes conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e
        o terceiro valor tem peso 5. */

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            double nota1 = scanner.nextDouble();
            double nota2 = scanner.nextDouble();
            double nota3 = scanner.nextDouble();
            double mediaPonderada = ((nota1 * 2.0) + (nota2 * 3.0) + (nota3 * 5.0)) / (2.0 + 3.0 + 5.0);
            System.out.printf("%.1f%n", mediaPonderada);
        }
        scanner.close();
    }
}
