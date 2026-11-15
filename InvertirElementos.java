
import java.util.Scanner;

public class InvertirElementos {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[6];

        System.out.println("INVERTIR ELEMENTOS DE UN ARREGLO");

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("\nArreglo original:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        // Invertir el arreglo
        for (int i = 0; i < numeros.length / 2; i++) {

            int temporal = numeros[i];

            numeros[i] = numeros[numeros.length - 1 - i];

            numeros[numeros.length - 1 - i] = temporal;
        }

        System.out.println("\n\nArreglo invertido:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        entrada.close();
    }
}
