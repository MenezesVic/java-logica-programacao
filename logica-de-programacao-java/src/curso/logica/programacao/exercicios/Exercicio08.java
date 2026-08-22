package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        /*
         * Exercício 8 — Números primos (desafio)Peça um número e verifique se ele é
         * primo ou não
         * (use um loop para testar se é divisível por outros números além de 1 e ele
         * mesmo).
         */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();

        boolean ePrimo = true;

        if (numero < 2) {
            ePrimo = false;
        } else {
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    ePrimo = false;
                    break;
                }
            }
        }
        if (ePrimo) {
            System.out.println("O número " + numero + " é primo.");
        } else {
            System.out.println("O número " + numero + " não é primo.");
        }
        scanner.close();
    }
}
