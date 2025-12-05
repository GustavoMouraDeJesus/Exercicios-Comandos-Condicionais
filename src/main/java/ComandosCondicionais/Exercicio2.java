package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner divisao = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = divisao.nextInt();

        if (num % 10 == 0) {
            System.out.println("O número é divisível por 10.");
        } else if (num % 5 == 0) {
            System.out.println("O número é divisível por 5.");
        } else if (num % 2 == 0) {
            System.out.println("O número é divisível por 2.");
        } else {
            System.out.println("O número não é divisível por 10, 5 ou 2.");
        }

        divisao.close();
    }
}
