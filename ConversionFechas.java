
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConversionFechas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        try {
            System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
            String fechaTexto = entrada.nextLine();

            LocalDate fecha = LocalDate.parse(fechaTexto);

            LocalDate unaSemanaDespues = fecha.plusWeeks(1);
            LocalDate unMesAntes = fecha.minusMonths(1);

            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Fecha original: " + fecha);
            System.out.println("Una semana despues: "
                    + unaSemanaDespues);
            System.out.println("Un mes antes: " + unMesAntes);

        } catch (DateTimeParseException e) {
            System.out.println("Error: ingresa una fecha valida "
                    + "con formato YYYY-MM-DD.");
        }

        entrada.close();
    }
}
