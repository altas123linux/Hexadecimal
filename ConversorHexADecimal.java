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

    /**
     * Convierte una cadena hexadecimal con punto decimal (ej. "3.C") a un valor
     * decimal (double).
     * 
     * @param hexFlotante La cadena hexadecimal a convertir.
     * @return El valor decimal como double.
     * @throws NumberFormatException Si la cadena no es un formato hexadecimal
     *                               válido.
     */
    public static double hexFlotanteADecimal(String hexFlotante) throws NumberFormatException {
        // Separa la parte entera y la parte fraccionaria
        String[] partes = hexFlotante.split("\\."); // "\\." es la expresión regular para el punto
        String parteEnteraHex = partes[0];
        String parteFraccionariaHex = partes.length > 1 ? partes[1] : "";

        // 1. Convertir la parte entera
        long parteEnteraDecimal = 0;
        if (!parteEnteraHex.isEmpty()) {
            parteEnteraDecimal = Long.parseLong(parteEnteraHex, 16);
        }

        // 2. Convertir la parte fraccionaria
        double parteFraccionariaDecimal = 0.0;
        if (!parteFraccionariaHex.isEmpty()) {
            for (int i = 0; i < parteFraccionariaHex.length(); i++) {
                char hexDigit = parteFraccionariaHex.charAt(i);
                int valorDigito = Character.digit(hexDigit, 16); // Obtiene el valor decimal del dígito hex (0-15)

                if (valorDigito == -1) {
                    throw new NumberFormatException(
                            "Carácter hexadecimal inválido en la parte fraccionaria: " + hexDigit);
                }

                // La fórmula para la parte fraccionaria es:
                // d_i / 16^(i+1)
                // donde d_i es el valor decimal del dígito i-ésimo después del punto.
                parteFraccionariaDecimal += valorDigito / Math.pow(16, i + 1);
            }
        }

        // 3. Sumar ambas partes
        return (double) parteEnteraDecimal + parteFraccionariaDecimal;
    }
}