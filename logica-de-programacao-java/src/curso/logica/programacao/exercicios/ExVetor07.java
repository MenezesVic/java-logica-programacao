package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;

/*
7) Fazer um programa para ler um conjunto de N nomes de alunos, bem como as notas que eles tiraram no 1º e 2º semestres.
Cada uma dessas informações deve ser armazenada em um vetor. Depois, imprimir os nomes dos alunos aprovados,
considerando aprovados aqueles cuja média das notas seja maior ou igual a seis.
*/
public class ExVetor07 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String[] nomes = new String[n];
        double[] notaSemestre1 = new double[n];
        double[] notaSemestre2 = new double[n];

        for (int i = 0; i < notaSemestre2.length; i++) {
            nomes[i] = scanner.next();
            notaSemestre1[i] = scanner.nextDouble();
            notaSemestre2[i] = scanner.nextDouble();
        }

        System.out.println("Alunos Aprovados:");

        for (int i = 0; i < notaSemestre2.length; i++) {
            if ((notaSemestre1[i] + notaSemestre2[i]) / 2.0 >= 6.0) {
                System.out.println(nomes[i]);
            }
        }
        scanner.close();
    }
}
