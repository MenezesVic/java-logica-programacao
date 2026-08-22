package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1145 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        for (int i = 1; i <= y; i++) {

            if (i % x != 0) {
                System.out.print(i + " ");
            } else {
                System.out.println(i);
            }
        }

        scanner.close();
    }
}
