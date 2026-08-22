package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1132 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int maior = 0;
        int menor = 0;
        int soma = 0;

        if (x > y) {
            maior =  x;
            menor = y;
        } else {
            maior = y;
            menor = x;
        }

        for (int i = menor; i <= maior ; i++) {
            if (i % 13 != 0) {
                soma += i;
            }
        }
        System.out.println(soma);
        scanner.close();
    }
}
