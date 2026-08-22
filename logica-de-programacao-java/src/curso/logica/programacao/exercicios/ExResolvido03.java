package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExResolvido03 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        String nome1 = scanner.next();
        int idade1 = scanner.nextInt();
        String nome2 = scanner.next();
        int idade2 = scanner.nextInt();
        double media = (double) (idade1 + idade2) / 2;

        System.out.printf("A idade média de %s e %s é de%n%.1f anos", nome1, nome2, media);

        scanner.close();
    }
}
