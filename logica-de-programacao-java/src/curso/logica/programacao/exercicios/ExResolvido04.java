package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class ExResolvido04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int horas = n / 3600;
        int resto = n % 3600;

        int minutos = resto / 60;
        int segundos = resto % 60;

        System.out.println(horas + ":" + minutos + ":" + segundos);
        scanner.close();
    }
}
