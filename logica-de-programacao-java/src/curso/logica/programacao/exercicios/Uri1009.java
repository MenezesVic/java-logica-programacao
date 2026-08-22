package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1009 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double salarioFixo = scanner.nextDouble();
        double totalDeVendas = scanner.nextDouble();
        double total = salarioFixo + (totalDeVendas * 0.15);

        System.out.printf("TOTAL = R$ %.2f%n", total);
        scanner.close();

    }
}
