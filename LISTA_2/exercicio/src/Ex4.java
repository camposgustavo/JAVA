import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ex4 {
    public static void main(String[] args) {

        float Salariomin = 1621;

        Scanner scanner= new Scanner(System.in);

        System.out.println("Informe seu salário: ");
        float SalarioAtual= scanner.nextInt();

        float VezesSalariomin= SalarioAtual / Salariomin;

        System.out.println("Seu salario é equivalente a " + VezesSalariomin + " salários mínimos");

    }
}