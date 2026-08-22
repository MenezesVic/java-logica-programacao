package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1014 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int distanciaTotal = scanner.nextInt();
        double totalCombustivelGasto = scanner.nextDouble();
        double kmLitro = distanciaTotal / totalCombustivelGasto;

        System.out.printf("%.3f km/l%n", kmLitro);
        scanner.close();
    }
}
