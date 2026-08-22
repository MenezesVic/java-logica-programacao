package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ProblemaExemploVetor {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        double[] vet = new double[n];

        for (int i = 0; i < n; i++) {
            //Digite números para colocar no vetor
            double numeros = scanner.nextDouble();
            vet[i] = numeros;
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f%n", vet[i]);
        }

        scanner.close();
    }
}
