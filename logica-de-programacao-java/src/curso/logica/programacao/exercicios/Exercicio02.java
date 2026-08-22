package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = scanner.nextInt();

        String parOuImpar = (num % 2 == 0) ? "O número é Par." : "O número é Ímpar";
        System.out.println(parOuImpar);

        scanner.close();
    }
}
