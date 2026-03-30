public import java.util.Scanner;

public class Ex {
    public static void main(String[] args) {

        float Salariomin = 1621;

        Scanner scanner= new Scanner(System.in);

        System.out.println("Informe seu salário: ");
        float SalarioAtual= scanner.nextInt();

        float VezesSalariomin= SalarioAtual / Salariomin;

        System.out.println("Seu salario é equivalente a " + VezesSalariomin + " salários mínimos");

    }
} 
