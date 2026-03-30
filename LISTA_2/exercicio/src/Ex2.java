public import java.util.Scanner;
import java.time.Year;

public class Ex2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome= scanner.nextLine();

        System.out.println("Digite seu ano de nascimento: ");
        int anoNasciento= scanner.nextInt();

        int anoAtual= Year.now().getValue();
        int idade= anoAtual- anoNasciento;

        if (idade>17) {
            System.out.println(nome + " é maior de idade");
        }else {
            System.out.println(nome + " é menor de idade");
        }

        scanner.close();
    }
} {
    
}
