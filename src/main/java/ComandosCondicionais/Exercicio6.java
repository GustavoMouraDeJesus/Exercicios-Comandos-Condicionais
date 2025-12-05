package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = num.nextInt();

        int antecessor = numero - 1;
        int sucessor = numero + 1;

        System.out.println("Número: " + numero);
        System.out.println("Antecessor: " + antecessor);
        System.out.println("Sucessor: " + sucessor);

        num.close();
    }
}

