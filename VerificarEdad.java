
import java.util.Scanner;

public class VerificarEdad {

    // Metodo para verificar si puede votar
    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = entrada.nextInt();

        if (edad >= 0) {

            if (puedeVotar(edad)) {
                System.out.println("La persona puede votar.");
            } else {
                System.out.println("La persona no puede votar.");
            }

        } else {
            System.out.println("Error: ingresa una edad valida.");
        }

        entrada.close();
    }
}
