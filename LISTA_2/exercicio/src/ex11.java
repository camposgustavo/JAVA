/*Crie um programa em Java (utilize método recursivo) que o usuário informe um número e em seguida seja
calculado a sequência Fibonacci. O Sistema deverá validar para que o usuário informe um número positivo.*/
import java.util.Scanner;
public class ex11 {
public static int fibo (int n){
    if (n<= 1){
        return n;
    }
    return fibo (n-1) + fibo (n-2);
}
public static void main(String[] args){
    int n;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite um número postivo: ");
    n = scanner.nextInt();
    if (n < 0){
        System.out.println("insira um valor positivo! ");

    }
    else{
        for (int i = 0; i < n ; i++){
            System.out.print(fibo(i) + " ");
        }
    }

}

}
