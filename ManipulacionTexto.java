
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ManipulacionTexto {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Escribe un texto largo:");
        String texto = entrada.nextLine();

        Pattern patron = Pattern.compile(
                "\\bingeniería\\b",
                Pattern.CASE_INSENSITIVE
        );

        Matcher buscador = patron.matcher(texto);

        int contador = 0;

        while (buscador.find()) {
            contador++;
        }

        System.out.println("\n--- RESULTADO ---");
        System.out.println("La palabra ingenieria aparece "
                + contador + " veces.");

        entrada.close();
    }
}
