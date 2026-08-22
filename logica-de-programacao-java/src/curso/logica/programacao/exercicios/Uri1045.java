package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1045 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double maior = Math.max(a, Math.max(b, c));
        double menor = Math.min(a, Math.min(b, c));
        double meio = 0;

        if ((b >= a && a >= c) || (c >= a && a >= b)) {
            meio = a;
        } else if ((a >= b && b >= c) || (c >= b && b >= a)) {
            meio = b;
        } else {
            meio = c;
        }


        if (maior >= meio + menor) {
            System.out.println("NAO FORMA TRIANGULO");
        } else {
            if (Math.pow(maior, 2) == (meio * meio) + (menor * menor)) {
                System.out.println("TRIANGULO RETANGULO");
            } else if (Math.pow(maior, 2) > (meio * meio) + (menor * menor)) {
                System.out.println("TRIANGULO OBTUSANGULO");
            } else if (Math.pow(maior, 2) < (meio * meio) + (menor * menor)) {
                System.out.println("TRIANGULO ACUTANGULO");
            }

            if (maior == meio && meio == menor) {
                System.out.println("TRIANGULO EQUILATERO");
            } else if ((maior == menor) || (maior == meio) || (meio == menor)) {
                System.out.println("TRIANGULO ISOSCELES");
            }
        }
        scanner.close();
    }
}
