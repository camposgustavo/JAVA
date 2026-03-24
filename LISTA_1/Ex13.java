  /*Uma revendedora de carros usados paga a seus funcionários vendedores um salário fixo por mês,  mais  uma  
comissão  também  fixa  para  cada  carro  vendido  e mais  5%  do  valor  das  vendas  por  ele  efetuadas. Faça um 
programa em java que  leia o número de carros por ele vendidos, o valor  total de suas  vendas, o salário fixo e o valor 
que ele recebe por carro vendido. Calcule e escreva o salário final do  vendedor.  */
import java.util.Scanner;
public class Ex13 {
    public static void main(String[] args){
        float salariofixo, comissao, valorvendas, salariofinal;
        int carrosvendidos;
        
        Scanner scanner = new Scanner (System.in);
        System.out.println("Digite o número de carros vendidos:");
        carrosvendidos = scanner.nextln();
        System.out.println("Digite o valor total das vendas: "); 
        valorvendas = scanner.nextln();
        System.out.println("Digite o salário fixo:"); 
        salariofixo = scanner.nextln();
        System.out.println("Digite o valor que recebe por carro vendido: "); 
        comissao = scanner.nextln();

        salariofinal = salariofixo + (comissao * carrosvendidos) + (0.5f * valorvendas);
        System.out.println("O sálario final do vendedor é: " + salariofinal);

    }
  
}
