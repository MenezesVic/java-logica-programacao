package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExResolvido02 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double base = scanner.nextDouble();
        double altura = scanner.nextDouble();

        double areaRetangulo = base * altura;
        double perimetroRetangulo = 2.0 * (base + altura);
        double diagonalRetangulo = Math.sqrt(Math.pow(base, 2.0) + Math.pow(altura, 2.0));

        System.out.printf("AREA = %.4f%n", areaRetangulo);
        System.out.printf("PERIMETRO = %.4f%n", perimetroRetangulo);
        System.out.printf("DIAGONAL = %.4f%n", diagonalRetangulo);
        scanner.close();
    }
}
