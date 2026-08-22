package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1117 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double nota1 = scanner.nextDouble();
        double nota2 = scanner.nextDouble();
        double soma = 0;
        double media = 0;
        boolean notasValidas = false;
        boolean nota1Valida = false;
        boolean nota2Valida = false;

        while (notasValidas != true) {
            while (nota1Valida != true)
                if (nota1 < 0 || nota1 > 10.0) {
                    System.out.println("nota invalida");
                    nota1 = scanner.nextDouble();
                } else {
                    soma += nota1;
                    nota1Valida = true;
                }
            while (nota2Valida != true) {
                if (nota2 < 0 || nota2 > 10.0) {
                    System.out.println("nota invalida");
                    nota2 = scanner.nextDouble();
                } else {
                    soma += nota2;
                    nota2Valida = true;
                }
            }

            if (nota1Valida == true && nota2Valida == true) {
                media = soma / 2.0;
                System.out.printf("media = %.2f%n", media);
                notasValidas = true;
            }
        }

        scanner.close();
    }
}
