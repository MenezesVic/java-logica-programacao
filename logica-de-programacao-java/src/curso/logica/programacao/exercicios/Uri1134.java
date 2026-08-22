package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1134 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tipoCombustivel = scanner.nextInt();
        int contAlcool = 0;
        int contGasolina = 0;
        int contDiesel = 0;

        while (tipoCombustivel != 4) {

            if (tipoCombustivel == 1) {
                contAlcool += 1;
            } else if (tipoCombustivel == 2) {
                contGasolina += 1;
            } else if (tipoCombustivel == 3) {
                contDiesel += 1;
            }
            tipoCombustivel = scanner.nextInt();
        }

        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + contAlcool);
        System.out.println("Gasolina: " + contGasolina);
        System.out.println("Diesel: " + contDiesel);

        scanner.close();
    }
}
