
import java.util.Scanner;

public class AreaPerimetroCirculo {

    // Metodo para calcular el area
    public static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    // Metodo para calcular el perimetro
    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa el radio del circulo: ");
        double radio = entrada.nextDouble();

        if (radio > 0) {

            double area = calcularArea(radio);
            double perimetro = calcularPerimetro(radio);

            System.out.println("\n--- RESULTADOS ---");
            System.out.printf("Area del circulo: %.2f%n", area);
            System.out.printf("Perimetro del circulo: %.2f%n",
                    perimetro);

        } else {
            System.out.println("Error: el radio debe ser mayor que cero.");
        }

        entrada.close();
    }
}
