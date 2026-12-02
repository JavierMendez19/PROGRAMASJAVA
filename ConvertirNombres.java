
import java.util.Scanner;
import java.util.Locale;

public class ConvertirNombres {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nombre;

        System.out.println("--- CONVERTIDOR DE NOMBRES ---");

        do {
            System.out.print("\nIngresa un nombre completo "
                    + "(escribe salir para terminar): ");

            nombre = entrada.nextLine().trim();

            if (!nombre.equalsIgnoreCase("salir")
                    && !nombre.isEmpty()) {

                String nombreMayusculas =
                        nombre.toUpperCase(Locale.ROOT);

                System.out.println("Nombre convertido: "
                        + nombreMayusculas);
            }

        } while (!nombre.equalsIgnoreCase("salir"));

        System.out.println("\nPrograma finalizado.");

        entrada.close();
    }
}