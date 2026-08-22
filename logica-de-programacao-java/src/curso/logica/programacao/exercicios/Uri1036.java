package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1036 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        // calcular o valor de delta
        double delta = Math.pow(b, 2) - 4.0 * a * c;

        // verifica se delta é negativo ou divisão por zero
        if (delta < 0 || a == 0) {
            System.out.println("Impossível calcular");
        } else {
            // calcular as raízes x1 e x2
            double r1 = (-(b) + Math.sqrt(delta)) / (2.0 * a);
            double r2 = (-(b) - Math.sqrt(delta)) / (2.0 * a);
            System.out.printf("R1 = %.5f%n", r1);
            System.out.printf("R2 = %.5f%n", r2);
        }
        scanner.close();
    }
}
