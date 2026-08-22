package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1051 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double salario = scanner.nextDouble();
        double totalImposto = 0;


        if (salario <= 2000.00 && salario > 0) {
            System.out.println("Isento");
        } else if (salario <= 3000.00) {
            totalImposto = (salario - 2000.00) * 0.08;
        } else if (salario <= 4500.00) {
            totalImposto = 80.00 + ((salario - 3000.00) * 0.18);
        } else {
            totalImposto = 80.00 + 270.00 + ((salario - 4500) * 0.28);
        }

        if (totalImposto > 0) {
            System.out.printf("R$ %.2f%n", totalImposto);
        }
        scanner.close();
    }
}
