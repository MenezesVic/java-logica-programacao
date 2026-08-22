package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1008 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int numFuncionario = scanner.nextInt();
        int horasTrabalhadas = scanner.nextInt();
        double valorPorHora = scanner.nextDouble();
        double salario = horasTrabalhadas * valorPorHora;

        System.out.println("NUMBER = " + numFuncionario);
        System.out.printf("SALARY = U$ %.2f%n", salario);

        scanner.close();
    }
}
