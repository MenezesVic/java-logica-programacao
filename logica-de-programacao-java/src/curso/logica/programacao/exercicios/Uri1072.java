package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1072 {
    public static void main(String[] args) {
        /* Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que serão lidos em seguida.
        Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo,
        mostrando essas informações. */

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int contDentro = 0;
        int contFora = 0;

        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();

            if (x >= 10 && x <= 20) {
                contDentro += 1;
            } else {
                contFora += 1;
            }
        }
        System.out.println(contDentro + " in\n" + contFora + " out");
        scanner.close();
    }
}
