package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1101 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while(true) {

            int m = scanner.nextInt();
            int n = scanner.nextInt();

            if (m <= 0 || n <= 0) {
                break;
            }
            int maior = Math.max(m, n);
            int menor = Math.min(m, n);
            int soma = 0;

            for (int i = menor; i <= maior; i++) {
                System.out.print(i + " ");
                soma += i;
            }
            System.out.println("Sum=" + soma);
        }
        scanner.close();
    }
}
