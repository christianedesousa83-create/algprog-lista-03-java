package LISTA3JAVA;
import java.util.Scanner;

public class Exercicioum {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o primeiro número: ");
        double numero1 = Double.parseDouble(entrada.nextLine());

        System.out.print("\nDigite o segundo número: ");
        double numero2 = Double.parseDouble(entrada.nextLine());

        System.out.print("\nDigite o terceiro número: ");
        double numero3 = Double.parseDouble(entrada.nextLine());

        double maior = numero1;

        if (numero2 > maior){
            maior = numero2;  
        }
        if (numero3 > maior){
            maior = numero3;
        }
        double menor = numero1;

        if (numero2 < menor){
            menor = numero2;  
        }
        if (numero3 < menor){
            menor = numero3;
        }
        double media = (numero1 + numero2 + numero3) / 3;

        System.out.println("\nMaior número: " + maior);
        System.out.println("\nMenor número: " + menor);
        System.out.println("\nMédia: " + media);

        entrada.close();

    
    }
    
}
