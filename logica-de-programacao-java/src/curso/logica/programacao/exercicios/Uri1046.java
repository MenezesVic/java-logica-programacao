package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1046 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int horaInicial = scanner.nextInt();
        int horaFinal = scanner.nextInt();
        int horas = 0;

        if (horaFinal > horaInicial) {
            horas = horaFinal - horaInicial;
        } else if (horaFinal < horaInicial) {
            int horasPrimeiroDia = 24 - horaInicial;
            horas = horasPrimeiroDia + horaFinal;
        } else {
            horas = 24;
        }

        System.out.println("O JOGO DUROU " + horas + " HORA(S)");

        scanner.close();
    }
}
