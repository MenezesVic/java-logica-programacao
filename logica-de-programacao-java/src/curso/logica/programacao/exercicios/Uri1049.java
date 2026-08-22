package curso.logica.programacao.exercicios;

import java.util.Scanner;

public class Uri1049 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String palavra1 = scanner.next();
        String palavra2 = scanner.next();
        String palavra3 = scanner.next();

        if (palavra1.equalsIgnoreCase("vertebrado")) {
            if (palavra2.equalsIgnoreCase("ave")) {
                if (palavra3.equalsIgnoreCase("carnivoro")) {
                    System.out.println("aguia");
                } else if (palavra3.equalsIgnoreCase("onivoro")) {
                    System.out.println("pomba");
                }
            } else if (palavra2.equalsIgnoreCase("mamifero")) {
                if (palavra3.equalsIgnoreCase("onivoro")) {
                    System.out.println("homem");
                } else if (palavra3.equalsIgnoreCase("herbivoro")) {
                    System.out.println("vaca");
                }
            }
        } else if (palavra1.equalsIgnoreCase("invertebrado")) {
            if (palavra2.equalsIgnoreCase("inseto")) {
                if (palavra3.equalsIgnoreCase("hematofago")) {
                    System.out.println("pulga");
                } else if (palavra3.equalsIgnoreCase("herbivoro")) {
                    System.out.println("lagarta");
                }
            } else if (palavra2.equalsIgnoreCase("anelideo")) {
                if (palavra3.equalsIgnoreCase("hematofago")) {
                    System.out.println("sanguessuga");
                } else if (palavra3.equalsIgnoreCase("onivoro")) {
                    System.out.println("minhoca");
                }
            }
        }

        scanner.close();
    }
}
