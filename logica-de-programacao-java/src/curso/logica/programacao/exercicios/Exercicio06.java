package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        /* Exercício 6 — Soma de 1 até N Peça um número N e calcule a soma de todos os números inteiros de 1 até N,
        usando um while. */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n = scanner.nextInt();

        int i = 1;
        int soma = 0;

        while (i <= n) {
            soma += i;
            i++;
        }
        System.out.println("A soma deu: " + soma);
        scanner.close();
    }
}
