package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1040 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double n1 = scanner.nextDouble();
        double n2 = scanner.nextDouble();
        double n3 = scanner.nextDouble();
        double n4 = scanner.nextDouble();

        float media = (float) (((n1 * 2.0) + (n2 * 3.0) + (n3 * 4.0) + (n4 * 1.0)) / 10);

        System.out.printf("Media: %.1f%n", media);

        if (media < 5.0) {
            System.out.println("Aluno reprovado.");
        } else if (media <= 6.9) {
            System.out.println("Aluno em exame.");
            double notaExame = scanner.nextDouble();
            System.out.printf("Nota do exame: %.1f%n", notaExame);
            double mediaFinal = (notaExame + media) / 2.0;
            if (mediaFinal >= 5.0) {
                System.out.println("Aluno aprovado.");
                System.out.printf("Media final: %.1f%n", mediaFinal);
            } else {
                System.out.println("Aluno reprovado");
                System.out.printf("Media final: %.1f%n", mediaFinal);
            }
        } else {
            System.out.println("Aluno aprovado.");
        }

        scanner.close();
    }
}
