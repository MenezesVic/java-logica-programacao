package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class ExResolvido06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n1 = scanner.nextInt();
        int n2 = scanner.nextInt();
        int n3 = scanner.nextInt();

        int menor = n1;

        if (n2 > n3 && n3 < menor) {
            menor = n3;
        } else if (n3 > n2 && n2 < menor) {
            menor = n2;
        }
        System.out.println("MENOR = " + menor);

        scanner.close();
    }
}
