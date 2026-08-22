package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1142 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int contador = 0;

        for (int i = 0; i < n; ) {
            contador += 1;
            if (contador % 4 != 0) {
                System.out.print(contador + " ");
            } else if (contador % 4 == 0) {
                System.out.println("PUM");
                i++;
            }
        }
        scanner.close();
    }
}
