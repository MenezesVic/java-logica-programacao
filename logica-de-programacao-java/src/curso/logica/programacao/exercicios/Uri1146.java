package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1146 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        while (x != 0) {
            for (int i = 1; i < x; i++) {
                System.out.print(i + " ");
            }
            System.out.println(x);
            x = scanner.nextInt();
        }
        scanner.close();
    }
}
