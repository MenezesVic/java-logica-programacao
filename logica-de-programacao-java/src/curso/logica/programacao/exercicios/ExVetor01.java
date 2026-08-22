package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;

/*
1) Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida, mostrar na tela o maior número
do vetor (supor não haver empates). Mostrar também a posição do maior elemento.
 */
public class ExVetor01 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        double[] numeros = new double[n];

        // Armazenar os números em um vetor
        for (int i = 0; i < n; i++) {
            numeros[i] = scanner.nextDouble();
        }

        // Descobrir qual o maior número no vetor e a posição
        double maior = 0.0;
        int cont = 0;
        for (int i = 0; i < n; i++) {
            if (maior < numeros[i]) {
                maior = numeros[i];
                cont = i;
            }
        }
        System.out.println(maior);
        System.out.println(cont);
        scanner.close();
    }
}
