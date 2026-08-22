package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1143 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int limite = 0;
        int contador = 1;
        int resultado ;
        int multiplicar ;

        for (int i = 0; i < n; i++) {
            System.out.print(contador + " ");
            resultado = ((int) Math.pow(contador, 2));
            while (limite < 2) {
                if (limite == 0) {
                    System.out.print(resultado + " ");
                } else {
                    System.out.print(resultado);
                }

                multiplicar = resultado;
                resultado = multiplicar * contador;
                if (limite == 1) {
                    System.out.println();
                }
                limite += 1;
            }
            contador += 1;
            limite = 0;
        }
        scanner.close();
    }
}