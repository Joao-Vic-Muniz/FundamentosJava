import java.util.Random;
import java.util.Scanner;

public class GeradorDeSenha {
    public static void main( String[] args ) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Digite o tamanho da senha:");
        int tamanho = scanner.nextInt();

        String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder senha = new StringBuilder();

        for (int i = 0; i < tamanho; i++) {
            int indice = random.nextInt(caracteres.length());
            senha.append(caracteres.charAt(indice));
        }

        System.out.println("Senha gerada: " + senha);
        scanner.close();
    }
}
