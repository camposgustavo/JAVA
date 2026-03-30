import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Digite um numero inteiro: ");
        int numero = scanner.nextInt();

        int antecessor = numero-1;
        int sucessor = numero+1;

        System.out.println("Seu numero é: " + numero);
        System.out.println("Antecessor: " + antecessor);
        System.out.println("Sucessor: " + sucessor);
    }
}
