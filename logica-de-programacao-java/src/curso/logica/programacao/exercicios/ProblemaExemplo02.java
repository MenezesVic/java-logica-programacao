package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class ProblemaExemplo02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();
        int soma = 0;

        while (num != 0) {
            soma += num;
            num = scanner.nextInt();
        }

        System.out.println(soma);

        scanner.close();
    }
}
