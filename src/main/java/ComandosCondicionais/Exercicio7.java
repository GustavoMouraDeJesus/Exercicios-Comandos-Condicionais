package ComandosCondicionais;

public class Exercicio7 {
    public static void main(String[] args) {

        double media1 = (8 + 9 + 7) / 3.0;

        double media2 = (4 + 5 + 6) / 3.0;

        double soma = media1 + media2;

        double mediaDasMedias = soma / 2;

        System.out.println("Média de 8, 9 e 7: " + media1);
        System.out.println("Média de 4, 5 e 6: " + media2);
        System.out.println("Soma das duas médias: " + soma);
        System.out.println("Média das médias: " + mediaDasMedias);
    }
}

