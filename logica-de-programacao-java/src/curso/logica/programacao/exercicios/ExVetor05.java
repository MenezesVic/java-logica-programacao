package curso.logica.programacao.exercicios;
import java.util.Scanner;

/* 
5) Fazer um programa para ler um vetor de N números inteiros. Em seguida, mostrar na tela a média aritmética somente
dos números pares lidos. 
*/
public class ExVetor05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tamanho do vetor
        int n = scanner.nextInt();
        // Declarar o vetor
        int[] numeros = new int[n];

        // Colocar os números no vetor
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = scanner.nextInt();
        }

        // Declarar as variaveis pra guardar a soma e o contador de número par
        int soma = 0;
        int cont = 0;

        // Percorrer o vetor pra achar os números pares
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                soma += numeros[i];
                cont++;
            }
        }

        int media = soma / cont;
        System.out.println(media);

        scanner.close();
    }
}
