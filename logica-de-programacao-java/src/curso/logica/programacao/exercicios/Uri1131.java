package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1131 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int grenal = 1;
        int grenalTotal = 1;
        int vitoriaInter = 0;
        int vitoriaGremio = 0;
        int empate = 0;

        while (grenal == 1) {
            int golsInter = scanner.nextInt();
            int golsGremio = scanner.nextInt();

            if (golsInter > golsGremio) {
                vitoriaInter += 1;
            } else if (golsGremio > golsInter) {
                vitoriaGremio += 1;
            } else {
                empate += 1;
            }

            System.out.println("Novo grenal (1-sim 2-nao)");
            grenal = scanner.nextInt();

            if (grenal == 1) {
                grenalTotal += 1;
            }
        }

        System.out.println(grenalTotal + " grenais");
        System.out.println("Inter:" + vitoriaInter);
        System.out.println("Gremio:" + vitoriaGremio);
        System.out.println("Empates:" + empate);
        if (vitoriaInter > vitoriaGremio) {
            System.out.println("Inter venceu mais");
        } else if (vitoriaGremio > vitoriaInter) {
            System.out.println("Gremio venceu mais");
        }

        scanner.close();
    }
}
