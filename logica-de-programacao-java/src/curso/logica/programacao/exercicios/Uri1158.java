package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1158 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            int soma = 0;
            int contadorImpares = 1;
            for (int j = x; contadorImpares <= y; j++) {
                if (j % 2 == 0) {
                    continue;
                }
                soma += j;
                contadorImpares += 1;
            }
            System.out.println(soma);
        }
        scanner.close();
    }
}
