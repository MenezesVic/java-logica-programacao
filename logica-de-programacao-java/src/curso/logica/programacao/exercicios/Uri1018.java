package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1018 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int dinheiroTotal = scanner.nextInt();

        int cedula100 = dinheiroTotal / 100;
        int resto = dinheiroTotal % 100;

        int cedula50 = resto / 50;
        resto = resto % 50;

        int cedula20 = resto / 20;
        resto = resto % 20;

        int cedula10 = resto / 10;
        resto = resto % 10;

        int cedula5 = resto / 5;
        resto = resto % 5;

        int cedula2 = resto / 2;
        int cedula1 = resto % 2;

        System.out.println(dinheiroTotal);
        System.out.println(cedula100 + " nota(s) de R$ 100,00");
        System.out.println(cedula50 + " nota(s) de R$ 50,00");
        System.out.println(cedula20 + " nota(s) de R$ 20,00");
        System.out.println(cedula10 + " nota(s) de R$ 10,00");
        System.out.println(cedula5 + " nota(s) de R$ 5,00");
        System.out.println(cedula2 + " nota(s) de R$ 2,00");
        System.out.println(cedula1 + " nota(s) de R$ 1,00");

        scanner.close();
    }
}
