/*Faça um programa em Java onde o usuário informe dois valores e escolha a opção dos calculo. */
import java.util.Scanner;

public class ex9 {

    // Método para soma
    public int soma(int a, int b) {
        return a + b;
    }

    // Método para subtração
    public int subtracao(int a, int b) {
        return a - b;
    }

    // Método para multiplicação
    public int multiplicacao(int a, int b) {
        return a * b;
    }

    // Método para divisão
    public int divisao(int a, int b) {
        // Verificando se o divisor é zero antes de realizar a divisão
        if (b == 0) {
            System.out.println("Erro: Não é possível dividir por zero!");
            return Integer.MIN_VALUE; // Retorna um valor inválido para indicar erro
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ex9 calculadora = new ex9();

        // Entrada dos números
        System.out.print("Digite o primeiro número: ");
        int a = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int b = scanner.nextInt();

        // Menu de operações
        System.out.println("Escolha a operação desejada:");
        System.out.println("1. Soma");
        System.out.println("2. Subtração");
        System.out.println("3. Multiplicação");
        System.out.println("4. Divisão");

        // Leitura da escolha do usuário
        int escolha = scanner.nextInt();

        int resultado = 0;
        boolean erro = false;

        switch (escolha) {
            case 1:
                resultado = calculadora.soma(a, b);
                break;
            case 2:
                resultado = calculadora.subtracao(a, b);
                break;
            case 3:
                resultado = calculadora.multiplicacao(a, b);
                break;
            case 4:
                resultado = calculadora.divisao(a, b);
                if (resultado == Integer.MIN_VALUE) {
                    erro = true; // Se o resultado for inválido (divisão por zero), não mostra o resultado
                }
                break;
            default:
                System.out.println("Opção inválida!");
                erro = true;
                break;
        }

        // Se não houve erro, exibe o resultado
        if (!erro) {
            System.out.println("O resultado é: " + resultado);
        }
    }
}