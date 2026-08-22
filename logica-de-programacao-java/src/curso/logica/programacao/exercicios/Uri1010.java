package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1010 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        //int codigoPeca1 = scanner.nextInt();
        int numPecas1 = scanner.nextInt();
        double valorPeca1 = scanner.nextDouble();

        //int codigoPeca2 = scanner.nextInt();
        int numPecas2 = scanner.nextInt();
        double valorPeca2 = scanner.nextDouble();

        double valorPagar = (numPecas1 * valorPeca1) + (numPecas2 * valorPeca2);

        System.out.printf("VALOR A PAGAR: R$ %.2f%n", valorPagar);
        scanner.close();
    }
}
