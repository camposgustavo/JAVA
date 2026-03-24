import java.util.Scanner;
import java.util.ArrayList;
public class ex7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Digite 10 numeros inteiros");
        for(int i = 0;i<10;i++){
            System.out.print("Número"+(i+1)+": ");
            int num = scanner.nextInt();
            numeros.add(num);
        }

        System.out.println("\n Numeros na ordem informada: ");
        for(int num : numeros){
            System.out.println(num + " ");
        }

        System.out.println("\n\n Numeros na ordem inversa");
        for(int i = numeros.size() -1; i>=0;i--){
            System.out.print(numeros.get(i) + " ");
        }

        scanner.close();

    }
}