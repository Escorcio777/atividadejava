import java.util.Scanner;

public class SalarioPercentual1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário atual: R$ ");
        double salario = sc.nextDouble();

        System.out.print("Digite o percentual de aumento (%): ");
        double percentual = sc.nextDouble();

        double valorAumento = salario * (percentual / 100);
        double novoSalario = salario + valorAumento;

        System.out.println("Valor do aumento: R$ " + valorAumento);
        System.out.println("Novo salário: R$ " + novoSalario);

        sc.close();
    }
}
