package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExResolvido01 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Largura: ");
        double largura = scanner.nextDouble();

        System.out.println("Comprimento: ");
        double comprimento = scanner.nextDouble();

        System.out.println("Valor do metro quadrado: ");
        double valorMetroQuadrado = scanner.nextDouble();

        double area = comprimento * largura;
        double preco = area * valorMetroQuadrado;

        System.out.printf("Area = %.2f%n", area);
        System.out.printf("PRECO = %.2f%n", preco);

        scanner.close();
    }
}
