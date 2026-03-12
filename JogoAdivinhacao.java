import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativa = 0;

        System.out.println("Adivinhe o número entre 1 e 100!");
        System.out.println(numeroSecreto);



        while (tentativa != numeroSecreto) {
            System.out.print("Digite seu palpite: ");
            tentativa = scanner.nextInt();
            System.out.println("Tentativa " + tentativa);

            if (tentativa > numeroSecreto) {
                System.out.println("O número é MENOR!");
            } else if (tentativa < numeroSecreto) {
                System.out.println("O número é MAIOR!");
            } else {
                System.out.println("Parabéns! Você acertou o número!");
            }
        }
        scanner.close();
    }
}
