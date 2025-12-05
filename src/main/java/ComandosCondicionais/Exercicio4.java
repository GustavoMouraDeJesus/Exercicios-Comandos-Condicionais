package ComandosCondicionais;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner descrecende = new Scanner(System.in);

        System.out.print("Digite o valor A: ");
        int A = descrecende.nextInt();

        System.out.print("Digite o valor B: ");
        int B = descrecende.nextInt();

        System.out.print("Digite o valor C: ");
        int C = descrecende.nextInt();

        int maior, meio, menor;

        if (A >= B && A >= C) {
            maior = A;
            if (B >= C) {
                meio = B;
                menor = C;
            } else {
                meio = C;
                menor = B;
            }
        }

        else if (B >= A && B >= C) {
            maior = B;
            if (A >= C) {
                meio = A;
                menor = C;
            } else {
                meio = C;
                menor = A;
            }
        }

        else {
            maior = C;
            if (A >= B) {
                meio = A;
                menor = B;
            } else {
                meio = B;
                menor = A;
            }
        }

        System.out.println("Valores em ordem decrescente: " + maior + ", " + meio + ", " + menor);

        descrecende.close();
    }
}
