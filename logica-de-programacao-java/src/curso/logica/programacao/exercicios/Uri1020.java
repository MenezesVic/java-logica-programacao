package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1020 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int idadeEmDias = scanner.nextInt();
        int anos = idadeEmDias / 365;
        int restoDeAnos = idadeEmDias % 365;
        int meses = restoDeAnos / 30;
        int restoMeses = restoDeAnos % 30;

        System.out.println(anos + " ano(s)");
        System.out.println(meses + " mes(es)");
        System.out.println(restoMeses + " dia(s)");

        scanner.close();
    }
}
