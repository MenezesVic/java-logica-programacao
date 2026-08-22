package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1159 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int somaDePares = 0;

        while (x != 0) {

            if (x % 2 == 0) {
                somaDePares = x + (x + 2) + (x + 4) + (x + 6) + (x + 8);
            } else {
                x += 1;
                somaDePares = x + (x + 2) + (x + 4) + (x + 6) + (x + 8);
            }
            System.out.println(somaDePares);
            x = scanner.nextInt();
        }
        scanner.close();
    }
}
