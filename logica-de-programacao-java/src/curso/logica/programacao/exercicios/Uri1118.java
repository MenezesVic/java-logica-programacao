package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1118 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        int x = 0;
        double soma = 0;
        int cont = 0;
        double media = 0;

        while (x != 2) {
            double av1 = scanner.nextDouble();
            if (av1 >= 0 && av1 <= 10.0) {
                soma += av1;
                cont += 1;
            } else {
                boolean av1Valida = false;
                while (av1Valida == false) {
                    System.out.println("nota invalida");
                    av1 = scanner.nextDouble();
                    if (av1 >= 0 && av1 <= 10.0) {
                        soma += av1;
                        cont += 1;
                        av1Valida = true;
                    }
                }
            }

            double av2 = scanner.nextDouble();
            if (av2 >= 0 && av2 <= 10.0) {
                soma += av2;
                cont += 1;
            } else {
                boolean av2Valida = false;
                while (av2Valida == false) {
                    System.out.println("nota invalida");
                    av2 = scanner.nextDouble();
                    if (av2 >= 0 && av2 <= 10.0) {
                        soma += av2;
                        cont += 1;
                        av2Valida = true;
                    }
                }
            }

            if (cont == 2) {
                media = soma / 2.0;
                System.out.printf("media = %.2f%n", media);
            }

            System.out.println("novo calculo (1-sim 2-nao)");
            x = scanner.nextInt();
            while (x < 1 || x > 2) {
                System.out.println("novo calculo (1-sim 2-nao)");
                x = scanner.nextInt();
            }

            if (x == 1) {
                soma = 0;
                cont = 0;
                media = 0;
            }
        }
        scanner.close();
    }
}

