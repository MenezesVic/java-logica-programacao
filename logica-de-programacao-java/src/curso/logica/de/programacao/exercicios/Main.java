package curso.logica.de.programacao.exercicios;

import java.util.Locale;
import java.util.Scanner;
// Exercicio de Fixação sobre método
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        double nota1 = scanner.nextDouble();
        double nota2 = scanner.nextDouble();
        double nota3 = scanner.nextDouble();

        double media = calcularMedia(nota1, nota2, nota3);
        System.out.printf("Média das notas: %.1f%n", media);

        scanner.close();
    }

    public static double calcularMedia(double nota1, double nota2, double nota3){
        return (nota1 + nota2 + nota3) / 3.0;
    }
}
