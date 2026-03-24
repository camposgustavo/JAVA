import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Moedas usadas peso, dolar, guarani, renminbi

        System.out.println("Digite o valor monetario em reais (R$): ");
        double reais = scanner.nextDouble();

        double taxaPeso = 63.0;
        double taxaDolar = 0.20;
        double taxaGuarani = 1500.0;
        double taxaRenminbi = 1.30;

        double valorPeso = reais * taxaPeso;
        double valorDolar = reais * taxaDolar;
        double valorGuarani = reais * taxaGuarani;
        double valorRenminbi = reais * taxaRenminbi;

        System.out.println("\n Valor em diferentes moedas: ");
        System.out.println("A - peso argentido: " + valorPeso);
        System.out.println("B - dolar americano: " + valorDolar);
        System.out.println("C - guarani paraguaio: " + valorGuarani);
        System.out.println("E - Renminbi chinês: " + valorRenminbi);
    }
}
