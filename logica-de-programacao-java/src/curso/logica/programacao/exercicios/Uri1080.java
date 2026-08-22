package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1080 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int maior = 0;
        int posição = 0;
        for (int i = 1; i <= 100 ; i++) {
            int n = scanner.nextInt();
            if (n > maior) {
                maior = n;
                posição = i;
            }
        }
        System.out.println(maior);
        System.out.println(posição);
        scanner.close();
    }
}
