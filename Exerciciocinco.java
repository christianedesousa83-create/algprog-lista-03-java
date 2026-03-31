package LISTA3JAVA;
import java.util.Scanner;

public class Exerciciocinco {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o primeiro número: ");
        double n1 = Double.parseDouble(entrada.nextLine());

        System.out.print("\nDigite o segundo número: ");
        double n2 = Double.parseDouble(entrada.nextLine());

        System.out.print("\nDigite a operaçaõ (+, -, *, /, ^): ");
        String op = entrada.nextLine();

        if (op.equals("+")){
            double resultado = n1 + n2;
            System.out.println("\nResultado: " + resultado);

        }
        else if (op.equals("-")) {
            double resultado = n1 - n2;
            System.out.println("\nResultado: " + resultado);

        }
        else if (op.equals("*")) {
            double resultado = n1 * n2;
            System.out.println("\nResultado: " + resultado);

        }
        else if (op.equals("/")) {
            double resultado = n1 / n2;
            System.out.println("\nResultado: " + resultado);

        }
        else if (op.equals("^")) {
            double resultado =Math.pow(n1, n2);
            System.out.println("\nResultado: " + resultado);

        }
        else {
            System.out.println("\nSímbolo da operação inválido");

        }

        entrada.close();
    }
    
}
