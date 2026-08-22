package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1078 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Pedir o número ao usuário
        int numero = scanner.nextInt();

        // Tabuada de multiplicação até 10
        for (int i = 1; i < 11; i++) {
            System.out.println(i + " x " + numero + " = " + (i * numero));
        }
        scanner.close();
    }
}
