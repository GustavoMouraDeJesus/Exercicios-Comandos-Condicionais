package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        int soma = 0;
        int numero;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            numero = num.nextInt();
            soma += numero;
        }

        System.out.println("A soma dos 10 números é: " + soma);

        num.close();
    }
}

