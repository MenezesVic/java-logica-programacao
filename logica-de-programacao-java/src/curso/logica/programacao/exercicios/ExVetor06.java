package curso.logica.programacao.exercicios;
import java.util.Scanner;

/*
6) Fazer um programa para ler um conjunto de nomes de pessoas e suas respectivas idades. Depois, mostrar na tela o nome
da pessoa mais velha
*/
public class ExVetor06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tamanho do vetor
        int n = scanner.nextInt();

        // Declarar os vetores  
        String[] nomes = new String[n];
        int[] idades = new int[n];
        // Colocar nome e idade nos vetores
        for (int i = 0; i < idades.length; i++) {
            nomes[i] = scanner.next();
            idades[i] = scanner.nextInt();
        }

        // Declarar o mais velho
        String maisVelho = nomes[0];
        // Declarar a maior idade
        int maior = 0;

        for (int i = 0; i < idades.length; i++) {
            if (i == 0) {
                maior = idades[i];
            } else {
                if (idades[i] > maior) {
                    maisVelho = nomes[i];
                    maior = idades[i];
                }
            }
        }

        System.out.println("Pessoa mais velha: " + maisVelho);
        scanner.close();
    }
}
