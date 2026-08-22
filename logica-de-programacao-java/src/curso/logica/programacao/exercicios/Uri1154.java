package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1154 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int idade = scanner.nextInt();
        int cont = 0;
        int soma = 0;

        while (idade >= 0) {
            soma += idade;
            cont += 1;
            idade = scanner.nextInt();
        }
        double media = (double) soma / cont;

        System.out.printf("%.2f%n", media);

        scanner.close();
    }
}
