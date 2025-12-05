package ComandosCondicionais;

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        Scanner comida = new Scanner(System.in);

        int[] pratos = {180, 230, 250, 350};
        int[] sobremesas = {75, 110, 170, 200};
        int[] bebidas = {20, 70, 100, 65};

        System.out.println("Escolha o prato: 1-Vegetariano 2-Peixe 3-Frango 4-Carne");
        int p = comida.nextInt();

        System.out.println("Escolha a sobremesa: 1-Abacaxi 2-Sorvete diet 3-Mousse diet 4-Mousse chocolate");
        int s = comida.nextInt();

        System.out.println("Escolha a bebida: 1-Chá 2-Suco de laranja 3-Suco de melão 4-Refrigerante diet");
        int b = comida.nextInt();

        int total = pratos[p - 1] + sobremesas[s - 1] + bebidas[b - 1];

        System.out.println("Total de calorias da refeição: " + total + " cal");

        comida.close();
    }
}
