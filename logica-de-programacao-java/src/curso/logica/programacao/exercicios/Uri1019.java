package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1019 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int horas = n / 3600;
        int minutos =(n % 3600) / 60;
        int segundos = n % 60;

        System.out.println(horas + ":" + minutos + ":" + segundos);

        scanner.close();
    }
}
