package LISTA3JAVA;
import java.util.Scanner;
import java.util.Random;

public class Exercicioseis {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        System.out.print("\nDigite o primeiro número: ");
        int n1 = entrada.nextInt();

        System.out.print("\nDigite o segundo número: ");
        int n2 = entrada.nextInt();

        int menor, maior;

        if (n1 < n2) {
            menor = n1;
            maior = n2;
        } else {
            menor = n2;
            maior = n1;

        }

        int numeroSorteado = random.nextInt(maior - menor + 1) + menor;

        if (numeroSorteado % 2 == 0) {
            System.out.println("Número sorteado: " + numeroSorteado);
            System.out.println("\nEle é PAR");
        } else {
            System.out.println("\nNúmero sorteado: " + numeroSorteado);
            System.out.println("\nEle é ÍMPAR");

        }

        entrada.close();

    }
    
}
