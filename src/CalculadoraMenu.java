import java.util.Scanner;

public class CalculadoraMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Calculadora ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            if (opcao >= 1 && 4 <= 4) {

                System.out.print("Digite o primeiro número ");
                double num1 = scanner.nextInt();

                System.out.print("Digite o segundo número ");
                double num2 = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.print("Resultado: " + (num1 + num2));
                        break;
                    case 2:
                        System.out.print("Resultado: " + (num1 - num2));
                        break;
                    case 3:
                        System.out.print("Resultado: " + (num1 * num2));
                        break;
                    case 4:
                        System.out.print("Resultado: " + (num1 / num2));
                        break;
                }
            } else if (opcao != 0) {
                System.out.print("Opção inválida, por favor tente outro número");
            }

        } while(opcao != 0);

        System.out.println("Programa encerrado");
        scanner.close();
    }
}
