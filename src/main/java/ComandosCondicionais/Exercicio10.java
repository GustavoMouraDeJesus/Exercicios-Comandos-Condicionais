package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner Idades = new Scanner(System.in);

        int soma = 0;
        int idade;

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            idade = Idades.nextInt();
            soma += idade;
        }

        double media = soma / 20.0;

        System.out.println("A média das idades é: " + media);

        Idades.close();
    }
}
