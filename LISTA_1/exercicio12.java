
import java.util.Scanner;

//Faça um programa em java para  ler as dimensões de um retângulo (base e altura), 
// calcular e escrever a  área do retângulo. 
public class exercicio12 {
    public static void main(String[] args){
        int base, altura, area;
        
        Scanner scanner = new Scanner (System.in); 
        System.out.println("Digite a base do retângulo:");
        base = scanner.next();
        System.out.println("Digite a altura do retângulo: ")
        altura = scanner.next();
        area = base * altura;
        System.out.println("A área do retângulo é: " + area);

    }
}
