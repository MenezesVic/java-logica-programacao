package curso.logica.programacao.exercicios;
import java.util.Scanner;

/*
3) Faça um programa para ler dois vetores A e B, contendo N elementos cada. Em seguida, gere um terceiro vetor C onde
cada elemento de C é a soma dos elementos correspondentes de A e B. Imprima o vetor C gerado
*/
public class ExVetor03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Tamanho dos vetores
        int n = scanner.nextInt();
        // Declarando os vetores A,B e C
        int[] vetorA = new int[n];
        int[] vetorB = new int[n];
        int[] vetorC = new int[n];

        // Colocando números no Vetor A
        for (int i = 0; i < n; i++) {
            vetorA[i] = scanner.nextInt();
        }
        // Colocando números no Vetor B
        for (int i = 0; i < n; i++) {
            vetorB[i] = scanner.nextInt();
        }
        // Somando o Vetor A + Vetor B = Vetor c
        for (int i = 0; i < vetorC.length; i++) {
            vetorC[i] = vetorA[i] + vetorB[i];
        }
        // Mostrando os números do resultado da soma do Vetor A + Vetor B = Vetor C
        for (int numero : vetorC) {
            System.out.print(numero + " ");
        }

        scanner.close();
    }
}
