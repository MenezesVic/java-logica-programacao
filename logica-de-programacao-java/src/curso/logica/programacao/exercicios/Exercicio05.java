package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        /* Exercício 5 — Tabuada Peça um número e imprima a tabuada dele de 1 até 10, usando um for. */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();

        for (int i = 1; i <= 10 ; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        
        scanner.close();
    }
}
