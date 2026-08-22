package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1061 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        scanner.next();
        int diaInicio = scanner.nextInt();

        int horasInicio = scanner.nextInt();
        scanner.next();
        int minutosInicio = scanner.nextInt();
        scanner.next();
        int segundosInicio = scanner.nextInt();

        scanner.next();
        int diaFim = scanner.nextInt();

        int horasFim = scanner.nextInt();
        scanner.next();
        int minutosFim = scanner.nextInt();
        scanner.next();
        int segundosFim = scanner.nextInt();

        int totalInicio = (diaInicio * 86400) + (horasInicio * 3600) + (minutosInicio * 60) + segundosInicio;
        int totalFinal = (diaFim * 86400) + (horasFim * 3600) + (minutosFim * 60) + segundosFim;

        int duracaoEmSegundos = totalFinal - totalInicio;

        int dias = duracaoEmSegundos / 86400;
        int resto = duracaoEmSegundos % 86400;
        int horas = resto / 3600;
        resto %= 3600;
        int minutos = resto / 60;
        int segundos = resto % 60;

        System.out.println(dias + " dia(s)");
        System.out.println(horas + " hora(s)");
        System.out.println(minutos + " minuto(s)");
        System.out.println(segundos + " segundo(s)");

        scanner.close();
    }
}
