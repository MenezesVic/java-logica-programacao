package curso.logica.programacao.exercicios;

public class Exercicio03 {
    public static void main(String[] args) {

        int num1 = 51;
        int num2 = 34;
        int num3 = 41;
        int maior = num1;

        if (maior < num2) {
            maior = num2;
        } else if (maior < num3) {
            maior = num3;
        }
        System.out.println("O maior número é o " + maior);
    }
}
