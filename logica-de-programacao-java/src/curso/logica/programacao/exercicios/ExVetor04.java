package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;

/* 
4) Fazer um programa para ler um vetor de N números reais. Em seguida, mostrar na tela a média aritmética de todos
elementos. Depois mostrar todos os elementos do vetor que estejam abaixo da média.
*/
public class ExVetor04 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        double[] numeros = new double[n];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = scanner.nextDouble();
        }

        double soma = 0.0;
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
        double media = (double) soma / numeros.length;
        System.out.printf("%.3f%n", media);
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < media) {
                System.out.println(numeros[i]);
            }
        }

        scanner.close();
    }
}