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

    //método del conversor:
    public static double hexFlotanteADecimal(String hexString) throws NumberFormatException{

        //validamos la entrada:
        if(!hexString.matches("[0-9A-F]+\\\\.[0-9A-F]+")){
            throw new NumberFormatException("Formato no válido.");
        }

        //separamos la parte entera de la parte decimal del número:
        String[] partes = hexString.split("\\.");
        String parteEntera = partes[0];
        String parteFraccionaria = partes[1];

        //convertimos la parte entera:
        long entero = Long.parseLong(parteEntera, 16);

        //convertimos la parte fraccionaria:
        double fraccion = 0.0;

        for(int i = 0; i < parteFraccionaria.length(); i++){
            char c = parteFraccionaria.charAt(i);
            int valorDigito = Character.digit(c, 16);
            fraccion += valorDigito / Math.pow(16, i + 1);
        }

        //combinamos la parte entera con la parte fraccionaria:
        return entero + fraccion;
        
    }
}