package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;
/*
8) Tem-se um conjunto de dados contendo a altura e o sexo (M, F) de N pessoas. Fazer um programa que calcule e escreva:
° a maior e a menor altura do grupo
° a média de altura das mulheres
° o número de homens
*/

public class ExVetor08 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        double[] alturas = new double[n];
        char[] sexo = new char[n];

        double somaAlturaMulheres = 0.0;
        int contMulheres = 0;
        int contHomens = 0;
        for (int i = 0; i < sexo.length; i++) {
            alturas[i] = scanner.nextDouble();
            sexo[i] = scanner.next().charAt(0);

            if (sexo[i] == 'F') {
                somaAlturaMulheres += alturas[i];
                contMulheres++;
            } else {
                contHomens++;
            }
        }

        double media = somaAlturaMulheres / contMulheres;
        double maiorAltura = alturas[0];
        double menorAltura = alturas[0];

        for (int i = 0; i < sexo.length; i++) {
            if (alturas[i] > maiorAltura) {
                maiorAltura = alturas[i];
            }

            if (menorAltura > alturas[i]) {
                menorAltura = alturas[i];
            }
        }

        System.out.println("Menor altura = " + menorAltura);
        System.out.println("Maior altura = " + maiorAltura);
        System.out.printf("Media das alturas das mulheres = %.2f%n", media);
        System.out.println("Numero de homens = " + contHomens);
        scanner.close();
    }
}
