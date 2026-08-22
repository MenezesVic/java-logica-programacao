package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1048 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double salario = scanner.nextDouble();
        double reajusteGanho = 0;
        int percentual = 0;

        if (salario <= 400.00) {
            reajusteGanho = salario * 0.15;
            salario += reajusteGanho;
            percentual = 15;
        } else if (salario <= 800.00) {
            reajusteGanho = salario * 0.12;
            salario += reajusteGanho;
            percentual = 12;
        } else if (salario <= 1200.00) {
            reajusteGanho = salario * 0.10;
            salario += reajusteGanho;
            percentual = 10;
        } else if (salario <= 2000.00) {
            reajusteGanho = salario * 0.07;
            salario += reajusteGanho;
            percentual = 7;
        } else {
            reajusteGanho = salario * 0.04;
            salario += reajusteGanho;
            percentual = 4;
        }

        System.out.printf("Novo salario: %.2f%n", salario);
        System.out.printf("Reajuste ganho: %.2f%n", reajusteGanho);
        System.out.println("Em percentual: " + percentual + " %");

        scanner.close();
    }
}
