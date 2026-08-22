package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1017 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int tempoGasto = scanner.nextInt();
        int velocidadeMedia = scanner.nextInt();
        double quantidadeLitros = (double) tempoGasto * velocidadeMedia / 12;

        System.out.printf("%.3f%n", quantidadeLitros);
        scanner.close();
    }
}
