package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1007 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a, b, c, d;
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();
        d = scanner.nextInt();

        int diferenca = (a * b - c * d);

        System.out.println("DIFERENCA = " + diferenca);
        scanner.close();
    }
}
