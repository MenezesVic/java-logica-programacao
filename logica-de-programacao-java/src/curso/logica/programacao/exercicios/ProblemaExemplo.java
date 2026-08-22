package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;

public class ProblemaExemplo {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int n = scanner.nextInt();

        double[] numeros = new double[n];
        System.out.println("Digite os números: ");

        for (int i = 0; i < n; i++) {
            numeros[i] = scanner.nextDouble();
            if (i == (n - 1)) {
                for (int j = 0; j < n; j++) {
                    if (j == 0) {
                        System.out.println("Os números guardados no vetor ");
                    }
                    System.out.println(numeros[j]);
                }
            }
        }
        scanner.close();
    }
}
