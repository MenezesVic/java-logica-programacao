package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1071 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();
        
        int maximo = 0;
        int minimo = 0;
        
        if (x > y) {
            maximo = x;
            minimo = y;
        } else if (y > x) {
            maximo = y;
            minimo = x;
        }
        
        int soma = 0;

        for (int i = minimo + 1; i < maximo ; i++) {
            if (i % 2 != 0) {
                soma += i;
            }
        }
        System.out.println(soma);
        scanner.close();
    }
}
