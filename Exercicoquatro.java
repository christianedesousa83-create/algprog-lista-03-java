package LISTA3JAVA;
import java.util.Scanner;

public class Exercicoquatro {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o código (1, 2 ou 3): ");
        int opcao = entrada.nextInt();

        System.out.print("\nDigite o raio: ");
        double r = entrada.nextInt();

        double pi = 3.141592;

        switch (opcao){

            case 1:
                double perimetro = 2 * pi * r;
                System.out.println("\nPerimetro: " + perimetro);
                break;

            case 2:
                double area = pi * r * r;
                System.out.println("\nÁrea: " + area);
                break;

            case 3:
                double volume = (4.0 / 3.0) * pi * r * r * r;
                System.out.println("\nVolume: " + volume);

             default:
                System.out.println("\nCódigo inválido.");
        }

        entrada.close();
    }
}