package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1047 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int horaInicial = scanner.nextInt();
        int minutoInicial = scanner.nextInt();
        int horaFinal = scanner.nextInt();
        int minutoFinal = scanner.nextInt();

        int minutosIniciais = (horaInicial * 60) + minutoInicial;
        int minutosFinais = (horaFinal * 60) + minutoFinal;

        int diferenca = minutosFinais - minutosIniciais;
        int minutosDuracaoReal = 0;

        int horas = 0;
        int minutos = 0;

        if (diferenca < 0 || diferenca == 0) {
            minutosDuracaoReal = diferenca + 1440;
            horas = minutosDuracaoReal / 60;
            minutos = minutosDuracaoReal % 60;
        } else {
            horas = diferenca / 60;
            minutos = diferenca % 60;
        }

        System.out.println("O JOGO DUROU " + horas + " HORA(S) E " + minutos + " MINUTO(S)");

        scanner.close();
    }
}
