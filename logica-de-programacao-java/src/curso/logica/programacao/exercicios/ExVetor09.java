package curso.logica.programacao.exercicios;
import java.util.Locale;
import java.util.Scanner;

/*
9) Um comerciante deseja fazer o levantamento do lucro das mercadorias que ele comercializa. Para isto, mandou digitar
um conjunto de N mercadorias, cada uma contendo nome, preço de compra e preço de venda das mesmas. Fazer um
programa que leia tais dados e determine e escreva quantas mercadorias proporcionaram:
 lucro< 10%
 10% ≤ lucro ≤ 20%
 lucro> 20%
Determine e escreva também o valor total de compra e de venda de todas as mercadorias, assim como o
lucro total.
*/
public class ExVetor09 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        String[] mercadoria = new String[n];
        double[] precoDeCompra = new double[n];
        double[] precoDeVenda = new double[n];

        double valorTotalCompra = 0.0;
        double valorTotalVenda = 0.0;

        for (int i = 0; i < precoDeVenda.length; i++) {
            mercadoria[i] = scanner.next();
            precoDeCompra[i] = scanner.nextDouble();
            precoDeVenda[i] = scanner.nextDouble();
            valorTotalCompra += precoDeCompra[i];
            valorTotalVenda += precoDeVenda[i];
        }
        int contAbaixoDe10 = 0;
        int contEntre10e20 = 0;
        int acimaDe20 = 0;

        for (int i = 0; i < precoDeVenda.length; i++) {
            double lucroPercentual = (((precoDeVenda[i] - precoDeCompra[i]) / precoDeCompra[i]) * 100);

            if (lucroPercentual < 10.0) {
                contAbaixoDe10++;
            } else if (lucroPercentual < 20.0) {
                contEntre10e20++;
            } else {
                acimaDe20++;
            }
        }
        double lucroTotal = valorTotalVenda - valorTotalCompra;
        System.out.println("Lucro abaixo de 10%: " + contAbaixoDe10);
        System.out.println("Lucro entre 10% e 20%: " + contEntre10e20);
        System.out.println("Lucro acima de 20%: " + acimaDe20);
        System.out.printf("Valor total de compra: %.2f%n", valorTotalCompra);
        System.out.printf("Valor total de venda: %.2f%n", valorTotalVenda);
        System.out.printf("Lucro Total: %.2f%n", lucroTotal);
        scanner.close();
    }
}
