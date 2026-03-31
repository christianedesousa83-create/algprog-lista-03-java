package LISTA3JAVA;

import java.util.Scanner;

public class Exerciciodois {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o valor da compra: ");
        int compra = Integer.parseInt(entrada.nextLine());

        System.out.print("\nDigite o valor pago: ");
        int pago = Integer.parseInt(entrada.nextLine());

        if (pago < compra) {
            System.out.println("\nValor insuficiente para realizar a compra.");

        } else {
            int troco = pago - compra;

            System.out.println("\nTroco: R$ " + troco);

            int n50 = troco / 50;
            troco = troco % 50;

            int n20 = troco / 20;
            troco = troco % 20;

            int n10 = troco / 10;
            troco = troco % 10;

            int n5 = troco / 5;
            troco = troco % 5;

            int n2 = troco / 2;
            troco = troco % 2;

            int n1 = troco / 1;

            System.out.println("\nNotas de R$ 50: " + n50);
            System.out.println("\nNotas de R$ 20: " + n20);
            System.out.println("\nNotas de R$ 10: " + n10);
            System.out.println("\nNotas de R$ 5: " + n5);
            System.out.println("\nNotas de R$ 2: " + n2);
            System.out.println("\nNotas de R$ 1: " + n1);

        }

        entrada.close();

    }
    
}
