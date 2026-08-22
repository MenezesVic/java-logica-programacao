package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        /* Exercício 4 — Classificação de idade
        Peça a idade de uma pessoa e imprima:
        "Criança" se for menor que 12
        "Adolescente" se for entre 12 e 17
        "Adulto" se for 18 ou mais */

        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe a sua idade: ");
        int idade = scanner.nextInt();

        if (idade < 12) {
            System.out.println("Criança");
        } else if (idade <= 17) {
            System.out.println("Adolescente");
        } else {
            System.out.println("Adulto");
        }

        scanner.close();
    }
}
