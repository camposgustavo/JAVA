
/* Desenvolva um programa em que o usuário informe 5 frutas aleatórios e imprima essa lista em seguida. Ao imprimir 
não poderá imprimir frutas repetidas. Não poderá ser usado variável simples.  */

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args){
        String[] frutas = new String[5];
        Scanner scanner = new Scanner(System.in);
        for (int i=0; i<5 ; i++){
            System.out.println("Digite o nome de uma fruta:");
            frutas[i] = scanner.nextLine();

        }
        System.out.println("Frutas: ");
        for (int i=0; i<5; i++){
            boolean repetida = false;
            for (int j=0; j<i; j++){
                if (frutas[i].equalsIgnoreCase(frutas[j])){
                    repetida = true;
                    break;
                }
            }
            if (!repetida){
                System.out.println(frutas[i]);
            }
        }
    }
    
}
