import java.util.Scanner;

public class SalarioFinal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário base: R$ ");
        double salarioBase = sc.nextDouble();

        double gratificacao = salarioBase * 0.05;
        double imposto = salarioBase * 0.07;
        double salarioFinal = salarioBase + gratificacao - imposto;

        System.out.println("Salário a receber: R$ " + salarioFinal);

        sc.close();
    }
}
