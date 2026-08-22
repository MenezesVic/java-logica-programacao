package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1144 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int quadrado, cubo;

        for (int i = 1; i <= n; i++) {
            quadrado = i * i;
            cubo = i * i * i;
            System.out.println(i + " " + quadrado + " " + cubo);
            System.out.println(i + " " + (quadrado + 1) + " " + (cubo + 1));

        }
        scanner.close();
    }
}
