package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1011 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int raio = scanner.nextInt();
        double pi = 3.14159;
        double volumeEsfera = (double) 4 / 3 * pi * Math.pow(raio, 3);

        System.out.printf("VOLUME = %.3f%n", volumeEsfera);
        scanner.close();
    }
}
