import java.util.Scanner;

public class ConversorHexADecimal {

    //Se crea una expresion regular que permite la validacion de entrada con una constante
    private static final String REGEX = "^[0-9A-F]+(\\.[0-9A-F]+)?$";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un número hexadecimal (ej. 1A, 3.C, FF.F):");
        String hexString = scanner.nextLine().toUpperCase(); // Convertir a mayúsculas para manejar A-F

        //en este segmento se valida la entrada del numero hexadecimal
        if (!hexString.matches(REGEX)) {
            System.out.println("Por favor ingrese un numero hexadecimal valido.");
            scanner.close();
            return;
        }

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
                        "Error: El número ingresado no es válido en base 16 (solo 0–9 y A–F).");
            }
        }
        scanner.close();

    }
    //Se crea la funcion hexFlotanteADecimal para conversion de punto flotante a decimal
    public static double hexFlotanteADecimal(String hexadecimal) {
        try {
            String[] partes = hexadecimal.split("\\.");
            String parteEntera = partes[0];
            String parteFraccionaria = partes.length > 1 ? partes[1] : "0";

            long entero = Long.parseLong(parteEntera, 16);
            double fraccion = 0.0;
            for (int i = 0; i < parteFraccionaria.length(); i++) {
                char hex = parteFraccionaria.charAt(i);
                int digit = Character.digit(hex, 16);
                if (digit == -1) throw new NumberFormatException();
                fraccion += digit / Math.pow(16, i + 1);
            }
            return entero + fraccion;
        } catch (Exception e) {
            throw new NumberFormatException("Error al convertir número hexadecimal flotante.");
        }
    }
}
