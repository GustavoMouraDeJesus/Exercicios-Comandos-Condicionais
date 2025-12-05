package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner voto = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = voto.nextInt();

        if (idade < 16) {
            System.out.println("Você não pode votar");
        } else if (idade >= 18 && idade < 65) {
            System.out.println("Voto obrigatório");
        } else {
            System.out.println("Voto não obrigatório");
        }

        voto.close();
    }
}
