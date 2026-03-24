/*Faça um programa em que o usuário informe um número e seja calculado o fatorial. O programa deverá travar os
valores, sendo obrigatório o usuário informar um número positivo e deverá usar a recursão*/
import java.util.Scanner;
public class Ex10 {
public static int fatorial(int n){
    if (n ==0){
        return 1;
    }
    return n * fatorial(n-1);
}
public static void main (String[] args){
    int n;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite um número positivo: ");
    n = scanner.nextInt();

    if (n <0){
        System.out.println("Digite um número positivo !");
    }
    else{
        System.out.println("O fatorial do número escolhido é :" + fatorial(n));
    }



}

}
