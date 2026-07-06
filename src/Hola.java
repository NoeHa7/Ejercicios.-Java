import java.util.Scanner;

public class Hola {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cual es tu nombre:");
        String nombre = scanner.nextLine();
        System.out.println("Cual es tu edad:");
        int edad = scanner.nextInt();

        System.out.println("Hola, " + nombre + ". Tienes " + edad + " años ¡Bienvenido a Java!");



    }
}
