
import java.util.Scanner;

/**
 * Conversor de numeros hexadecimales (enteros y flotantes) a decimal
 *
 * @author acha
 */
public class ConversorHexADecimal {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Conversor de Hexadecimal a Decimal");
        System.out.println("Escriba 'salir' para finalizar el programa");
        
        while (true) {
            System.out.println("Ingrese un número hexadecimal (ej. 1A, 3.C, FF.F):");
            String hexString = scanner.nextLine().trim().toUpperCase(); // Quita espacios y convierte a mayúsculas para manejar A-F
            
            //Opcion de salida del sistema.
            if(hexString.equalsIgnoreCase("SALIR")){
                System.out.println("Saliendo del sistema...");
                break;
            }
            
            //Validacion de entrada vacia.
            if (hexString.isEmpty()) {
                System.out.println("No se ha introducido ningun valor");
                scanner.close();
                continue;
            }

            // Deteccion de un numero flotante o entero
            if (hexString.contains(".")) {
                try {
                    double decimalValue = hexFlotanteADecimal(hexString);
                    System.out.printf("El valor decimal (flotante) de %s es: %f%n", hexString, decimalValue);
                } catch (NumberFormatException e) {
                    System.out.println("Error: Formato hexadecimal de punto flotante no válido.");
                }
            } else {
                //Validar que el numero ingresado tenga el formato valido (0-9, A-F).
                if (!hexString.matches("^[0-9A-F]+$")) {
                    System.out.println(" Formato hexadecimal entero no válido. Use solo 0-9 o A-F.\n");
                    continue;
                }
                // Caso de número hexadecimal entero
                try {
                    long decimalValue = Long.parseLong(hexString, 16);
                    System.out.printf("El valor decimal (entero) de %s es: %d%n", hexString, decimalValue);
                } catch (NumberFormatException e) {
                    System.out.println("Error: Formato hexadecimal entero no válido."
                            + " Asegúrese de que no contenga caracteres no validos"
                            + " en el sistema hexadecimal.");
                }
            }
            scanner.close();
        }
    }

    /**
     * Convierte un numero hexadecimal con parte fraccionaria (con punto) a
     * decimal.
     *
     * @param hexString numero decimal (ej. A-F)
     * @return valor decimal equivalente al numero de entrada
     * @throws NumberFormatException si el formato ingresado por el usuario no
     * es valido.
     */
    public static double hexFlotanteADecimal(String hexString) throws NumberFormatException {

        //validamos de formato: parte entera y fraccionaria
        if (!hexString.matches("^[0-9A-F]+\\\\.[0-9A-F]+$")) {
            throw new NumberFormatException("Formato no válido.");
        }

        //Separar la parte entera de la parte decimal del número:
        String[] partes = hexString.split("\\.");
        String parteEntera = partes[0];
        String parteFraccionaria = partes[1];

        //Convertir la parte entera:
        long entero = Long.parseLong(parteEntera, 16);

        //Convertir la parte fraccionaria:
        double fraccion = 0.0;

        for (int i = 0; i < parteFraccionaria.length(); i++) {
            int valorDigito = Character.digit(parteFraccionaria.charAt(i), 16);
            fraccion += valorDigito / Math.pow(16, i + 1);
        }

        //Resultado final
        return entero + fraccion;

    }
}
