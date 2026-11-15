
import java.util.Scanner;

public class SumaElementos {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[5];
        int suma = 0;

        System.out.println("SUMA DE ELEMENTOS DE UN ARREGLO");

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();

            suma = suma + numeros[i];
        }

        System.out.println("\nRESULTADO");
        System.out.println("La suma total es: " + suma);

        entrada.close();
    }
}

