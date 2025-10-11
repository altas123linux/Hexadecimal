import java.util.Scanner;

public class ConversorHexADecimal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un número hexadecimal (ej. 1A, 3.C, FF.F):");
        String hexString = scanner.nextLine().toUpperCase(); // Convertir a mayúsculas para manejar A-F

        if (hexString.contains(".")) {
            // Caso de número hexadecimal de punto flotante
            try {
                double decimalValue = hexFlotanteADecimal(hexString);
                System.out.printf("El valor decimal (flotante) de %s es: %f%n", hexString, decimalValue);
            } catch (NumberFormatException e) {
                System.out.println("Error: Formato hexadecimal de punto flotante no válido.");
            }
        } else {
            // Caso de número hexadecimal entero
            try {
                long decimalValue = Long.parseLong(hexString, 16);
                System.out.printf("El valor decimal (entero) de %s es: %d%n", hexString, decimalValue);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Error: Formato hexadecimal entero no válido. Asegúrese de que no contenga caracteres no validos en el sistema hexadecimal.");
            }
        }
        scanner.close();
    }
}