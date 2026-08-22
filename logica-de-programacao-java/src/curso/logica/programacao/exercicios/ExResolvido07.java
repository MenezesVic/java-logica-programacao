package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExResolvido07 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int idade = scanner.nextInt();
        int contador = 0;
        int soma = 0;

        while (idade >= 0) {
            soma += idade;
            contador += 1;
            idade = scanner.nextInt();
        }

        if (contador == 0) {
            System.out.println("Impossivel calcular");
        } else {
            double media =  (double) soma / contador;
            System.out.printf("%.2f%n", media);
        }

        scanner.close();
    }
}
