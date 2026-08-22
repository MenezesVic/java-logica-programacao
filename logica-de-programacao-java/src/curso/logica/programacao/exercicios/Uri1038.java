package curso.logica.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class Uri1038 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int codigoItem = scanner.nextInt();
        int quantidadeItem = scanner.nextInt();
        double total = 0;

        switch (codigoItem) {
            case 1:
                total = quantidadeItem * 4.0;
                break;
            case 2:
                total = quantidadeItem * 4.50;
                break;
            case 3:
                total = quantidadeItem * 5.0;
                break;
            case 4:
                total = quantidadeItem * 2.0;
                break;
            case 5:
                total = quantidadeItem * 1.50;
                break;
        }
        System.out.printf("Total: R$ %.2f%n", total);

        scanner.close();
    }
}
