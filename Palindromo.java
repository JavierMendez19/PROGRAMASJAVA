
import java.util.Scanner;
import java.text.Normalizer;

public class Palindromo {

    // Metodo para verificar si un texto es palindromo
    public static boolean esPalindromo(String texto) {

        String limpio = Normalizer.normalize(
                texto.toLowerCase(),
                Normalizer.Form.NFD
        ).replaceAll("\\p{M}", "")
         .replaceAll("[^a-z0-9]", "");

        String invertido = new StringBuilder(limpio)
                .reverse()
                .toString();

        return limpio.equals(invertido);
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa una palabra o frase: ");
        String texto = entrada.nextLine();

        if (esPalindromo(texto)) {
            System.out.println("Es un palindromo");
        } else {
            System.out.println("No es palindromo");
        }

        entrada.close();
    }
}

