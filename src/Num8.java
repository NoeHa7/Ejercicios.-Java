import java.util.Scanner;

public class Num8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int suma = 0;
        String respuesta = "si";

        while (respuesta.equalsIgnoreCase("si")) {
            System.out.println("Ingresa un numero: ");
            int numero = scanner.nextInt();

            suma += numero;

            System.out.println("Quieres ingresar otro numero? (si/no): ");
            respuesta = scanner.next();

        }
        System.out.println("La suma total es: " + suma);
        scanner.close();






    }
}
