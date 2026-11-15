
import java.util.Scanner;

public class OrdenamientoBurbuja {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad;

        System.out.println("ORDENAMIENTO BURBUJA");
        System.out.println("-------------------------");

        // Solicitar cantidad de elementos
        do {
            System.out.print("Cuantos numeros deseas ingresar?: ");
            cantidad = entrada.nextInt();

            if (cantidad <= 0) {
                System.out.println("Ingresa una cantidad mayor que cero.");
            }

        } while (cantidad <= 0);

        // Crear arreglo dinamico
        int[] numeros = new int[cantidad];

        // Llenar el arreglo
        for (int i = 0; i < cantidad; i++) {

            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        // Ordenamiento burbuja
        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int temporal = numeros[j];

                    numeros[j] = numeros[j + 1];

                    numeros[j + 1] = temporal;
                }
            }
        }

        // Mostrar arreglo ordenado
        System.out.println("\nARREGLO ORDENADO DE MENOR A MAYOR:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println();

        entrada.close();
    }
}
