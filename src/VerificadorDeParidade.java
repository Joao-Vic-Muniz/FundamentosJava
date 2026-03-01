import java.util.Scanner;

public class VerificadorDeParidade {
    public static  void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número para verificar se é par");
        int numero = scanner.nextInt();

        if(numero % 2 == 0) {
            System.out.println("O numero " + numero + " é par");
        } else {
            System.out.println("O numero " + numero + " é ímpar");
        }
    }
}
