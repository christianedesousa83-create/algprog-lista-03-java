package LISTA3JAVA;
import java.util.Scanner;

public class Exerciciotres {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o valor de a: ");
        double a = entrada.nextDouble();

        System.out.print("\nDigite o valor de b: ");
        double b = entrada.nextDouble();

        System.out.print("\nDigite o valor de c: ");
        double c = entrada.nextDouble();

        if (a == 0) {

            if (b == 0) {
                System.out.println("\nNão é uma equação válida.");
            } else {
                double x = -c / b;
                System.out.println("\nEquação de primeiro grau.");
                System.out.println("\nRaiz: " + x);
            }
        }

        else {
           
            double delta = (b * b) - (4 * a * c);

            if (delta == 0) {
                System.out.println("\nNão possui raízes reais.");
            }

            else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.println("\nUma única raiz: " + x);
            }

            else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);

                System.out.println("\nDuas raízes: ");
                System.out.println("\nx1 = " + x1);
                System.out.println("\nx2 = " + x2);
            }
        }

        entrada.close(); 
    }
}
    