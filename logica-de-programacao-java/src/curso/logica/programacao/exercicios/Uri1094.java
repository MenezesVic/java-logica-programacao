package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1094 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Indicar as quantidades de casos
        int n = scanner.nextInt();

        // Variáveis para guardar as quantidades de cobaias
        int coelhos = 0;
        int ratos = 0;
        int sapos = 0;
        int totalCobaias = 0;

        for (int i = 0; i < n; i++) {
            int qtdCobaias = scanner.nextInt();
            char animal = scanner.next().toUpperCase().charAt(0);
            totalCobaias += qtdCobaias;
            if (animal == 'C') {
                coelhos += qtdCobaias;
            } else if (animal == 'R') {
                ratos += qtdCobaias;
            } else {
                sapos += qtdCobaias;
            }

        }

        double percCoelhos = ((double) coelhos / totalCobaias) * 100;
        double percRatos = ((double) ratos / totalCobaias) * 100;
        double percSapos = ((double) sapos / totalCobaias) * 100;

        System.out.println("Total: " + totalCobaias + " cobaias");
        System.out.println("Total de coelhos: " + coelhos);
        System.out.println("Total de ratos: " + ratos);
        System.out.println("Total de sapos: " + sapos);
        System.out.printf("Percentual de coelhos: %.2f %%%n", percCoelhos);
        System.out.printf("Percentual de ratos: %.2f %%%n", percRatos);
        System.out.printf("Percentual de sapos: %.2f %%%n", percSapos);
        scanner.close();
    }
}
