package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        /*Exercício 7 — Contador regressivo Peça um número e imprima uma contagem regressiva até 0,
        e no final imprima "Fim!".  */
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();

        while (numero >= 0) {
            System.out.println(numero);
            numero--;
        }

        System.out.println("FIM!");
        scanner.close();
    }
}
